package com.saas.employeefinance.security;

import static com.saas.employeefinance.security.ProvisioningManifest.*;
import static org.junit.jupiter.api.Assertions.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.source.util.JavacTask;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import javax.tools.*;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ProvisioningManifestTest {
    // Public Ed25519 example vector (RFC 8032), exclusively a deterministic test fixture.
    static final HexFormat HEX = HexFormat.of();
    static final String KEY_ID = "test-only";
    static final UUID ID = UUID.fromString("aaaaaaaa-1234-4321-aaaa-000000000001");
    static final UUID BINDING = new UUID(1,2), PRIOR = new UUID(3,4);
    static final String ISSUER = ActiveTenantProperties.LOCAL_FIXTURE_ISSUER;
    static final Target TARGET = new Target("test-service","test-installation","standalone","test-aud");
    static final ObjectMapper JSON = new ObjectMapper();
    final KeyFactory factory = KeyFactory.getInstance("Ed25519");
    final PrivateKey signing = factory.generatePrivate(new PKCS8EncodedKeySpec(HEX.parseHex(
            "302e020100300506032b6570042204209d61b19deffd5a60ba844af492ec2cc44449c5697b326919703bac031cae7f60")));
    final Anchor anchor = new Anchor(TARGET,"Ed25519",KEY_ID,factory.generatePublic(
            new X509EncodedKeySpec(HEX.parseHex("302a300506032b6570032100d75a980182b10ab7d54bfed3c964073a0ee172f3daa62325af021a68f707511a"))));
    final Records records = new Records();
    ProvisioningManifestTest() throws Exception {}

    static String hash(byte[] bytes) throws Exception {
        return HEX.formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }

    static final class Records implements Authority {
        String approved;
        record Tuple(String tenant, UUID bindingId, String issuer, String subject) {}
        record ScopedRef(String tenant, UUID ref) {}
        final Map<String, BindingState> bindings = new HashMap<>();
        final Map<UUID, Receipt> decisions = new HashMap<>();
        final Map<Key, Receipt> manifests = new HashMap<>();
        final Map<Tuple, UUID> actors = new HashMap<>();
        final Set<ScopedRef> references = new HashSet<>();

        void register(Tuple tuple, UUID ref) {
            actors.put(tuple, ref);
            references.add(new ScopedRef(tuple.tenant(), ref));
        }

        void record(Receipt receipt) {
            decisions.put(receipt.decisionId(), receipt);
            manifests.put(receipt.key(), receipt);
        }

        public byte[] artifact(String ref) { return ref.getBytes(StandardCharsets.UTF_8); }
        public boolean ownerApproved(String digest,String owner,Evidence evidence) {
            return digest.equals(approved) && owner.equals("test-owner") && evidence.ref().equals("test-decision");
        }
        public Optional<BindingState> binding(String tenant) {
            return Optional.ofNullable(bindings.get(tenant));
        }
        public boolean actorExists(BindingState binding, String subject, UUID ref) {
            var tuple = new Tuple(binding.tenant(), binding.bindingId(), binding.issuer(), subject);
            return actors.containsKey(tuple) || references.contains(new ScopedRef(binding.tenant(), ref));
        }
        public Optional<Receipt> byDecision(UUID id) { return Optional.ofNullable(decisions.get(id)); }
        public Optional<Receipt> byManifest(Key key) { return Optional.ofNullable(manifests.get(key)); }
    }

    ObjectNode artifact(boolean actor) throws Exception {
        var n = JSON.createObjectNode();
        n.put("schema_version",1).put("manifest_id",new UUID(5,6).toString()).put("revision",1)
                .put("service",TARGET.service()).put("installation",TARGET.installation()).put("scope",TARGET.scope())
                .put("audience",TARGET.audience()).put("decision_id",ID.toString())
                .put("decision_type",actor ? "REGISTER_ACTOR" : "AUTHORIZE_BINDING")
                .put("decided_at","2026-01-01T00:00:00Z").put("owner","test-owner")
                .put("tenant_id","tenant-A").put("issuer",ISSUER).put("binding_id",BINDING.toString());
        n.putObject("owner_decision").put("ref","test-decision").put("sha256",hash(records.artifact("test-decision")));
        n.putArray("evidence").addObject().put("ref","test-evidence").put("sha256",hash(records.artifact("test-evidence")));
        if (actor) {
            n.put("subject"," é 😀 ").put("actor_ref",new UUID(7,8).toString())
                    .put("expected_predecessor",PRIOR.toString()).put("expected_sequence",2);
            records.bindings.put("tenant-A",new BindingState("tenant-A",ISSUER,BINDING,PRIOR,2,true));
        } else {
            n.putNull("expected_predecessor").put("expected_sequence",0);
        }
        return n;
    }

    Envelope sign(byte[] bytes) throws Exception {
        Signature s = Signature.getInstance("Ed25519");
        s.initSign(signing);
        s.update(bytes);
        return new Envelope("Ed25519",KEY_ID,s.sign());
    }

    Result approved(byte[] bytes) throws Exception {
        records.approved = hash(bytes);
        return verify(bytes,sign(bytes),anchor,records);
    }

    @Test void validAndReplay() throws Exception {
        var n = artifact(false);
        byte[] bytes = JSON.writeValueAsBytes(n);
        var result = approved(bytes);
        assertEquals(Outcome.VALIDATED,result.outcome());
        var d = result.decision();
        records.record(new Receipt(d.key(),ID,hash(bytes)));
        var replay = approved(bytes);
        assertEquals(Outcome.IDENTICAL_REPLAY,replay.outcome());
        assertEquals(hash(bytes),replay.verifiedSha256());
        n.put("decided_at","2026-02-01T00:00:00Z");
        assertThrows(IllegalArgumentException.class,()->approved(JSON.writeValueAsBytes(n)));
        assertThrows(IllegalArgumentException.class,()->approved(JSON.writeValueAsBytes(n.put("revision",2))));
        n.put("revision",1).put("decision_id",new UUID(8,9).toString());
        assertThrows(IllegalArgumentException.class,()->approved(JSON.writeValueAsBytes(n)));
    }

    @Test void unrelatedReceiptCannotSatisfyEitherLookup() throws Exception {
        var bytes = JSON.writeValueAsBytes(artifact(false));
        records.record(new Receipt(new Key(new UUID(9,9),2),new UUID(8,9),hash(bytes)));
        assertEquals(Outcome.VALIDATED,approved(bytes).outcome());
    }

    @Test void rejectsWrongReceiptKeyEvenWhenLookupsAgree() throws Exception {
        byte[] bytes = JSON.writeValueAsBytes(artifact(false));
        Key expected = new Key(new UUID(5,6),1);
        var wrong = new Receipt(new Key(expected.manifestId(),2),ID,hash(bytes));
        records.decisions.put(ID,wrong);
        records.manifests.put(expected,wrong);
        assertThrows(IllegalArgumentException.class,()->approved(bytes));
    }

    @Test void rejectsDisagreementBetweenReceiptIndexes() throws Exception {
        byte[] bytes = JSON.writeValueAsBytes(artifact(false));
        Key key = new Key(new UUID(5,6),1);
        records.record(new Receipt(key,ID,hash(bytes)));
        records.manifests.put(key,new Receipt(key,new UUID(8,9),hash(bytes)));
        assertThrows(IllegalArgumentException.class,()->approved(bytes));
    }

    @Test void tupleOccupiedByDifferentReference() throws Exception {
        var bytes = JSON.writeValueAsBytes(artifact(true));
        records.register(new Records.Tuple("tenant-A",BINDING,ISSUER," é 😀 "),new UUID(9,9));
        assertThrows(IllegalArgumentException.class,()->approved(bytes));
    }

    @Test void referenceOccupiedByDifferentSubject() throws Exception {
        var bytes = JSON.writeValueAsBytes(artifact(true));
        records.register(new Records.Tuple("tenant-A",BINDING,ISSUER,"different"),new UUID(7,8));
        assertThrows(IllegalArgumentException.class,()->approved(bytes));
    }

    @Test void exactRegistrationWithoutEitherCollision() throws Exception {
        var bytes = JSON.writeValueAsBytes(artifact(true));
        records.register(new Records.Tuple("tenant-a",BINDING,ISSUER," é 😀 "),new UUID(7,8));
        records.register(new Records.Tuple("tenant-A",BINDING,ISSUER,"é 😀"),new UUID(9,9));
        assertEquals(" é 😀 ",approved(bytes).decision().subject());
        records.bindings.clear();
        assertThrows(IllegalArgumentException.class,()->approved(bytes));
    }

    @Test void rejectsDifferentNonSelfPredecessor() throws Exception {
        var n = artifact(true).put("expected_predecessor",new UUID(9,9).toString());
        assertThrows(IllegalArgumentException.class,()->approved(JSON.writeValueAsBytes(n)));
    }

    @Test void inactiveBindingDeniesFreshRegistrationButAllowsHistoricalReplay() throws Exception {
        var bytes = JSON.writeValueAsBytes(artifact(true));
        var fresh = approved(bytes);
        records.bindings.put("tenant-A",new BindingState("tenant-A",ISSUER,BINDING,PRIOR,2,false));
        assertThrows(IllegalArgumentException.class,()->approved(bytes));
        records.record(new Receipt(fresh.decision().key(),ID,hash(bytes)));
        // Only the historical receipt agrees. The binding remains inactive.
        assertEquals(Outcome.IDENTICAL_REPLAY,approved(bytes).outcome());
        assertFalse(records.bindings.get("tenant-A").active());
    }

    @ParameterizedTest
    @ValueSource(strings={"version","type","extra","tenant","issuer","longIssuer","blank","long","unicode","uuid",
            "actorEncoding","predecessor","sequence","binding","service","installation","scope","audience","evidence",
            "noEvidence","noActor","bindingWithActor","duplicate","trailing","invalidUtf8"})
    void rejectsEvenWithValidSignatureAndOwnerApproval(String fault) throws Exception {
        var n = artifact(true);
        switch (fault) {
            case "version" -> n.put("schema_version",2);
            case "type" -> n.put("decision_type","RENAME");
            case "extra" -> n.put("extra",1);
            case "tenant" -> n.put("tenant_id"," tenant");
            case "issuer" -> n.put("issuer","http://bad.invalid");
            case "longIssuer" -> n.put("issuer",ISSUER+"a".repeat(2048));
            case "blank" -> n.put("subject"," ");
            case "long" -> n.put("subject","😀".repeat(256));
            case "uuid" -> n.put("decision_id",ID.toString().toUpperCase(Locale.ROOT));
            case "actorEncoding" -> n.put("actor_ref","01");
            case "predecessor" -> n.put("expected_predecessor",ID.toString());
            case "sequence" -> n.put("expected_sequence",1);
            case "binding" -> n.put("binding_id",ID.toString());
            case "service","installation","scope","audience" -> n.put(fault,"other");
            case "evidence" -> ((ObjectNode)n.get("evidence").get(0)).put("sha256","0".repeat(64));
            case "noEvidence" -> n.remove("evidence");
            case "noActor" -> n.remove("actor_ref");
            case "bindingWithActor" -> { n = artifact(false); n.put("subject","unexpected"); }
            default -> { }
        }
        String json = JSON.writeValueAsString(n);
        if (fault.equals("unicode")) json = json.replace(n.get("subject").textValue(),"\\ud800");
        if (fault.equals("duplicate")) json = "{\"\\u0072evision\":1,"+json.substring(1);
        if (fault.equals("trailing")) json += " {}";
        byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
        if (fault.equals("invalidUtf8")) bytes[10]=(byte)0xff;
        assertThrows(IllegalArgumentException.class,()->approved(bytes));
    }

    @Test void verifiedDigestTracksWireBytesEvenForEqualDecisions() throws Exception {
        byte[] compact = JSON.writeValueAsBytes(artifact(false));
        byte[] pretty = JSON.writerWithDefaultPrettyPrinter().writeValueAsBytes(artifact(false));
        Result first = approved(compact);
        Result second = approved(pretty);
        assertEquals(first.decision(),second.decision());
        assertEquals(hash(compact),first.verifiedSha256());
        assertEquals(hash(pretty),second.verifiedSha256());
        assertNotEquals(first.verifiedSha256(),second.verifiedSha256());
    }

    @Test void signatureBytesAreImmutable() throws Exception {
        byte[] bytes = JSON.writeValueAsBytes(artifact(false));
        byte[] expected = sign(bytes).signature();
        byte[] input = expected.clone();
        Envelope envelope = new Envelope("Ed25519",KEY_ID,input);
        input[0] ^= 1;
        envelope.signature()[1] ^= 1;
        assertArrayEquals(expected,envelope.signature());
        records.approved = hash(bytes);
        assertEquals(Outcome.VALIDATED,verify(bytes,envelope,anchor,records).outcome());
    }

    @Test void compilerRejectsOrdinarySamePackageResultConstruction() throws Exception {
        String code = """
                package com.saas.employeefinance.security;
                class Caller {
                    ProvisioningManifest.Result attempt(ProvisioningManifest.Decision d) {
                        return new ProvisioningManifest.Result(d, ProvisioningManifest.Outcome.VALIDATED, "");
                    }
                }
                """;
        var source = new SimpleJavaFileObject(URI.create("string:///Caller.java"),JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) { return code; }
        };
        var compiler = ToolProvider.getSystemJavaCompiler();
        var diagnostics = new DiagnosticCollector<JavaFileObject>();
        try (var manager = compiler.getStandardFileManager(diagnostics,Locale.ROOT,StandardCharsets.UTF_8)) {
            var task = (JavacTask)compiler.getTask(null,manager,diagnostics,List.of("-proc:none"),null,List.of(source));
            task.analyze();
            var errors = diagnostics.getDiagnostics().stream()
                    .filter(d -> d.getKind() == Diagnostic.Kind.ERROR).toList();
            assertEquals(1,errors.size(),errors.toString());
            assertTrue(errors.getFirst().getMessage(Locale.ROOT).contains("private access"),errors.toString());
        }
    }

    @Test void detachedIntegrityAndIndependentTrustRequired() throws Exception {
        var bytes = JSON.writeValueAsBytes(artifact(false));
        var sig = sign(bytes);
        assertThrows(IllegalArgumentException.class,()->verify(bytes,sig,anchor,records));
        records.approved = hash(bytes);
        for (var bad : List.of(new Envelope("unknown",KEY_ID,sig.signature()),
                new Envelope("Ed25519","other",sig.signature()),new Envelope("Ed25519",KEY_ID,new byte[64]))) {
            assertThrows(IllegalArgumentException.class,()->verify(bytes,bad,anchor,records));
        }
        assertThrows(IllegalArgumentException.class,()->verify(bytes,sig,null,records));
        assertThrows(IllegalArgumentException.class,()->verify(bytes,sig,new Anchor(null,"Ed25519",KEY_ID,anchor.key()),records));
        byte[] spaced = Arrays.copyOf(bytes,bytes.length+1);
        spaced[bytes.length]=' ';
        records.approved = hash(spaced);
        assertThrows(IllegalArgumentException.class,()->verify(spaced,sig,anchor,records));
        assertEquals(Outcome.VALIDATED,verify(spaced,sign(spaced),anchor,records).outcome());
    }
}
