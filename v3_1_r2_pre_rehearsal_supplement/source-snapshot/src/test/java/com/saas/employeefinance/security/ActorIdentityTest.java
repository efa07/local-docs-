package com.saas.employeefinance.security;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class ActorIdentityTest {
    private static final String ISSUER = "https://ISSUER.example.test/";

    @Test void issuerByteAndSubjectScalarBoundariesApplyIndependently() {
        String issuer = ISSUER + "x".repeat(2048 - ISSUER.length());
        String subject = "😀".repeat(255);
        assertThat(new ActorIdentity(issuer, subject).subject()).isEqualTo(subject);
        assertThatIllegalArgumentException().isThrownBy(() -> new ActorIdentity(issuer + "x", subject));
        assertThatIllegalArgumentException().isThrownBy(() -> new ActorIdentity(issuer, subject + "x"));
    }

    @Test void rejectsUnsupportedIssuerAndSubjectRepresentations() {
        for (String issuer : new String[] {null, "", "https://host.test:", "https://host.test:65536",
                "http://host.test", ISSUER + "é", ISSUER + "%GG", ISSUER + " ", ISSUER + "?a",
                "https://user@host.test", ISSUER + "\ud800"}) {
            assertThatIllegalArgumentException().isThrownBy(() -> new ActorIdentity(issuer, "actor"));
        }
        for (String subject : new String[] {null, "", " ", "a\ud800", "a\udc00"}) {
            assertThatIllegalArgumentException().isThrownBy(() -> new ActorIdentity(ISSUER, subject));
        }
    }

    @Test void equalityNeverNormalizesOrMergesIssuerAndSubject() {
        var original = new ActorIdentity(ISSUER, " e\u0301 ");
        assertThat(original.subject()).isEqualTo(" e\u0301 ");
        assertThat(original).isNotEqualTo(new ActorIdentity(ISSUER, " é "));
        assertThat(original).isNotEqualTo(new ActorIdentity(ISSUER, "e\u0301"));
        assertThat(original).isNotEqualTo(new ActorIdentity("https://issuer.example.test/", original.subject()));
    }
}
