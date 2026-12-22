package com.saas.employeefinance.security;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.StreamReadFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.Signature;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HexFormat;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/** Offline validation only. No importer, custody implementation or mutable receipt store. */
final class ProvisioningManifest {
    private ProvisioningManifest() {}
    enum Type { AUTHORIZE_BINDING, REGISTER_ACTOR }
    record Target(String service, String installation, String scope, String audience) {}
    record Evidence(String ref, String sha256) {}
    record Key(UUID manifestId, long revision) {}
    record Decision(Key key, Target target, UUID decisionId, Type type, Instant decidedAt,
                    String owner, String tenant, String issuer, UUID bindingId, String subject,
                    UUID actorRef, UUID predecessor, long sequence, Evidence ownerDecision,
                    List<Evidence> evidence) {}
    record Envelope(String algorithm, String keyId, byte[] signature) {
        Envelope {
            signature = signature.clone();
        }

        @Override public byte[] signature() {
            return signature.clone();
        }
    }
    record Anchor(Target target, String algorithm, String keyId, PublicKey key) {}
    record BindingState(String tenant, String issuer, UUID bindingId, UUID decisionId, long sequence, boolean active) {}
    record Receipt(Key key, UUID decisionId, String sha256) {}
    enum Outcome { VALIDATED, IDENTICAL_REPLAY }

    /** Independently authenticated owner approval and coherent installation-specific state.
     * Implementations must distinguish confirmed absence from an unavailable lookup (throw).
     */
    interface Authority {
        byte[] artifact(String reference);
        boolean ownerApproved(String manifestDigest, String owner, Evidence ownerDecision);
        Optional<BindingState> binding(String tenant);
        boolean actorExists(BindingState binding, String subject, UUID actorRef);
        Optional<Receipt> byDecision(UUID decisionId);
        Optional<Receipt> byManifest(Key key);
    }

    /** Evidence of an offline check, including the digest of its exact signed input. */
    static final class Result {
        private final Decision decision;
        private final Outcome outcome;
        private final String verifiedSha256;

        private Result(Decision decision, Outcome outcome, String verifiedSha256) {
            this.decision = decision;
            this.outcome = outcome;
            this.verifiedSha256 = verifiedSha256;
        }

        Decision decision() { return decision; }
        Outcome outcome() { return outcome; }
        String verifiedSha256() { return verifiedSha256; }
    }

    private static final ObjectMapper JSON = new ObjectMapper(JsonFactory.builder()
            .enable(StreamReadFeature.STRICT_DUPLICATE_DETECTION).build())
            .enable(DeserializationFeature.FAIL_ON_TRAILING_TOKENS);

    static Result verify(byte[] input, Envelope envelope, Anchor anchor, Authority authority) {
        try {
            byte[] original = input.clone();
            require("Ed25519".equals(envelope.algorithm()) && envelope.algorithm().equals(anchor.algorithm())
                    && !anchor.keyId().isBlank() && anchor.keyId().equals(envelope.keyId()));
            Signature verifier = Signature.getInstance("Ed25519");
            verifier.initVerify(anchor.key());
            verifier.update(original);
            require(verifier.verify(envelope.signature()));
            String digest = digest(original);
            String json = StandardCharsets.UTF_8.newDecoder().decode(ByteBuffer.wrap(original)).toString();
            Decision d = parse(JSON.readTree(json));
            require(d.target().equals(anchor.target()));
            verifyEvidence(d.ownerDecision(), authority);
            for (Evidence item : d.evidence()) verifyEvidence(item, authority);
            require(authority.ownerApproved(digest, d.owner(), d.ownerDecision()));

            Receipt expected = new Receipt(d.key(), d.decisionId(), digest);
            var byId = authority.byDecision(d.decisionId());
            var byKey = authority.byManifest(d.key());
            if (byId.isPresent() || byKey.isPresent()) {
                require(byId.equals(Optional.of(expected)) && byKey.equals(byId));
                return new Result(d, Outcome.IDENTICAL_REPLAY, digest);
            }
            var binding = authority.binding(d.tenant());
            if (d.type() == Type.REGISTER_ACTOR) {
                BindingState expectedBinding = new BindingState(d.tenant(), d.issuer(), d.bindingId(),
                        d.predecessor(), d.sequence(), true);
                require(binding.equals(Optional.of(expectedBinding)));
                require(!authority.actorExists(expectedBinding, d.subject(), d.actorRef()));
            } else {
                require(binding.isEmpty());
            }
            return new Result(d, Outcome.VALIDATED, digest);
        } catch (Exception invalid) {
            throw new IllegalArgumentException("Provisioning manifest could not be verified");
        }
    }

    private static Decision parse(JsonNode n) {
        Type type = Type.valueOf(string(n, "decision_type"));
        var names = new HashSet<>(Set.of("schema_version","manifest_id","revision","service","installation",
                "scope","audience","decision_id","decision_type","decided_at","owner","tenant_id","issuer",
                "binding_id","expected_predecessor","expected_sequence","owner_decision","evidence"));
        if (type == Type.REGISTER_ACTOR) names.addAll(Set.of("subject","actor_ref"));
        fields(n, names);
        require(number(n, "schema_version") == 1);
        long revision = number(n, "revision");
        require(revision > 0);
        String tenant = string(n, "tenant_id"), issuer = string(n, "issuer");
        require(TenantSecurityContext.validTenant(tenant) && ActorIdentity.validIssuer(issuer));
        String subject = null;
        UUID actor = null, predecessor = null;
        long seq = number(n, "expected_sequence");
        if (type == Type.REGISTER_ACTOR) {
            subject = string(n, "subject");
            require(ActorIdentity.validSubject(subject) && seq > 0);
            actor = uuid(n, "actor_ref");
            predecessor = uuid(n, "expected_predecessor");
        } else {
            require(n.get("expected_predecessor").isNull() && seq == 0);
        }
        var evidence = new ArrayList<Evidence>();
        var refs = new HashSet<String>();
        require(n.get("evidence").isArray() && !n.get("evidence").isEmpty());
        for (JsonNode item : n.get("evidence")) {
            Evidence entry = evidence(item);
            require(refs.add(entry.ref()));
            evidence.add(entry);
        }
        UUID decisionId = uuid(n,"decision_id");
        require(!decisionId.equals(predecessor));
        return new Decision(new Key(uuid(n,"manifest_id"),revision),
                new Target(string(n,"service"),string(n,"installation"),string(n,"scope"),string(n,"audience")),
                decisionId,type,Instant.parse(string(n,"decided_at")),string(n,"owner"),tenant,issuer,
                uuid(n,"binding_id"),subject,actor,predecessor,seq,evidence(n.get("owner_decision")),List.copyOf(evidence));
    }

    private static Evidence evidence(JsonNode n) {
        fields(n, Set.of("ref","sha256"));
        String hash = string(n,"sha256");
        require(hash.matches("[0-9a-f]{64}"));
        return new Evidence(string(n,"ref"),hash);
    }

    private static void verifyEvidence(Evidence item, Authority authority) throws Exception {
        require(item.sha256().equals(digest(authority.artifact(item.ref()))));
    }

    private static String digest(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }

    private static void fields(JsonNode n, Set<String> expected) {
        require(n instanceof ObjectNode && n.size() == expected.size());
        expected.forEach(field -> require(n.has(field)));
    }

    private static String string(JsonNode n, String field) {
        JsonNode value = n.get(field);
        require(value != null && value.isTextual());
        String s = value.textValue();
        require(!s.isBlank() && StandardCharsets.UTF_8.newEncoder().canEncode(s));
        return s;
    }

    private static UUID uuid(JsonNode n, String field) {
        String text = string(n,field);
        UUID id = UUID.fromString(text);
        require(id.toString().equals(text));
        return id;
    }

    private static long number(JsonNode n, String field) {
        JsonNode v = n.get(field);
        require(v.isIntegralNumber() && v.canConvertToLong());
        return v.longValue();
    }

    private static void require(boolean condition) {
        if (!condition) throw new IllegalArgumentException();
    }
}
