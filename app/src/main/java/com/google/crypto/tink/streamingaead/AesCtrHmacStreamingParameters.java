package com.google.crypto.tink.streamingaead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class AesCtrHmacStreamingParameters extends StreamingAeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f41302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f41303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashType f41304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashType f41305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f41306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Integer f41307f;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f41308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f41309b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashType f41310c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private HashType f41311d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f41312e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Integer f41313f;

        public Builder() {
            this.f41308a = null;
            this.f41309b = null;
            this.f41310c = null;
            this.f41311d = null;
            this.f41312e = null;
            this.f41313f = null;
        }

        public AesCtrHmacStreamingParameters a() {
            if (this.f41308a == null) goto L59;
            Integer r3 = this.f41309b;
            if (r3 == null) goto L57;
            if (this.f41310c == null) goto L55;
            if (this.f41311d == null) goto L53;
            if (this.f41312e == null) goto L51;
            if (this.f41313f == null) goto L49;
            int r4 = 32;
            if (r3.intValue() == 16) goto L22;
            if (this.f41309b.intValue() == 32) goto L22;
            throw new GeneralSecurityException("derivedKeySizeBytes needs to be 16 or 32, not " + this.f41309b);
        L22:
            if (this.f41308a.intValue() < this.f41309b.intValue()) goto L47;
            if (this.f41313f.intValue() <= ((this.f41309b.intValue() + this.f41312e.intValue()) + 8)) goto L45;
            HashType r5 = this.f41311d;
            if (r5 != HashType.f41314b) goto L28;
            int r6 = 20;
        L30:
            if (r5 == HashType.f41315c) goto L34;
            r4 = r6;
        L34:
            if (r5 != HashType.f41316d) goto L37;
            r4 = 64;
        L37:
            if (this.f41312e.intValue() < 10) goto L43;
            if (this.f41312e.intValue() > r4) goto L43;
            return new AesCtrHmacStreamingParameters(this.f41308a, this.f41309b, this.f41310c, this.f41311d, this.f41312e, this.f41313f, null);
        L43:
            throw new GeneralSecurityException("hmacTagSize must be in range [10, " + r4 + "], but is " + this.f41312e);
        L28:
            r6 = 0;
            goto L30
        L45:
            throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedKeySizeBytes + hmacTagSizeBytes + 9, i.e., " + ((this.f41309b.intValue() + this.f41312e.intValue()) + 9));
        L47:
            throw new GeneralSecurityException("keySizeBytes needs to be at least derivedKeySizeBytes, i.e., " + this.f41309b);
        L49:
            throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be set");
        L51:
            throw new GeneralSecurityException("hmacTagSizeBytes needs to be set");
        L53:
            throw new GeneralSecurityException("hmacHashType needs to be set");
        L55:
            throw new GeneralSecurityException("hkdfHashType needs to be set");
        L57:
            throw new GeneralSecurityException("derivedKeySizeBytes needs to be set");
        L59:
            throw new GeneralSecurityException("keySizeBytes needs to be set");
        }

        public Builder b(int r3) {
            this.f41313f = Integer.valueOf(r3);
            return this;
        }

        public Builder c(int r3) {
            this.f41309b = Integer.valueOf(r3);
            return this;
        }

        public Builder d(HashType r3) {
            this.f41310c = r3;
            return this;
        }

        public Builder e(HashType r3) {
            this.f41311d = r3;
            return this;
        }

        public Builder f(Integer r3) {
            this.f41312e = r3;
            return this;
        }

        public Builder g(int r3) {
            this.f41308a = Integer.valueOf(r3);
            return this;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f41314b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f41315c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f41316d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41317a;

        static {
            f41314b = new HashType("SHA1");
            f41315c = new HashType("SHA256");
            f41316d = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f41317a = r3;
        }

        public String toString() {
            return this.f41317a;
        }
    }

    /* synthetic */ AesCtrHmacStreamingParameters(Integer r3, Integer r4, HashType r5, HashType r6, Integer r7, Integer r8, c r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    public static Builder b() {
        return new Builder();
    }

    public int c() {
        return this.f41307f.intValue();
    }

    public int d() {
        return this.f41303b.intValue();
    }

    public HashType e() {
        return this.f41304c;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesCtrHmacStreamingParameters) == true) goto L5;
        return false;
    L5:
        AesCtrHmacStreamingParameters r5 = (AesCtrHmacStreamingParameters) r4;
        if (r5.h() == h()) goto L8;
    L19:
        return false;
    L8:
        if (r5.d() != d()) goto L19;
        if (r5.e() != e()) goto L19;
        if (r5.f() != f()) goto L19;
        if (r5.g() != g()) goto L19;
        if (r5.c() != c()) goto L19;
        return true;
    }

    public HashType f() {
        return this.f41305d;
    }

    public int g() {
        return this.f41306e.intValue();
    }

    public int h() {
        return this.f41302a.intValue();
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesCtrHmacStreamingParameters.class, this.f41302a, this.f41303b, this.f41304c, this.f41305d, this.f41306e, this.f41307f});
    }

    public String toString() {
        return "AesCtrHmacStreaming Parameters (IKM size: " + this.f41302a + ", " + this.f41303b + "-byte AES key, " + String.valueOf(this.f41304c) + " for HKDF, " + String.valueOf(this.f41304c) + " for HMAC, " + this.f41306e + "-byte tags, " + this.f41307f + "-byte ciphertexts)";
    }

    private AesCtrHmacStreamingParameters(Integer r3, Integer r4, HashType r5, HashType r6, Integer r7, Integer r8) {
        this.f41302a = r3;
        this.f41303b = r4;
        this.f41304c = r5;
        this.f41305d = r6;
        this.f41306e = r7;
        this.f41307f = r8;
    }
}
