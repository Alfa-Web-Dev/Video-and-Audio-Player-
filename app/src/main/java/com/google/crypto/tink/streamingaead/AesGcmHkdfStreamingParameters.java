package com.google.crypto.tink.streamingaead;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class AesGcmHkdfStreamingParameters extends StreamingAeadParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f41324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f41325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashType f41326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f41327d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f41328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f41329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashType f41330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f41331d;

        public Builder() {
            this.f41328a = null;
            this.f41329b = null;
            this.f41330c = null;
            this.f41331d = null;
        }

        public AesGcmHkdfStreamingParameters a() {
            if (this.f41328a == null) goto L34;
            Integer r3 = this.f41329b;
            if (r3 == null) goto L32;
            if (this.f41330c == null) goto L30;
            if (this.f41331d == null) goto L28;
            if (r3.intValue() == 16) goto L18;
            if (this.f41329b.intValue() == 32) goto L18;
            throw new GeneralSecurityException("derivedAesGcmKeySizeBytes needs to be 16 or 32, not " + this.f41329b);
        L18:
            if (this.f41328a.intValue() < this.f41329b.intValue()) goto L26;
            if (this.f41331d.intValue() <= (this.f41329b.intValue() + 24)) goto L24;
            return new AesGcmHkdfStreamingParameters(this.f41328a, this.f41329b, this.f41330c, this.f41331d, null);
        L24:
            throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be at least derivedAesGcmKeySizeBytes + 25, i.e., " + (this.f41329b.intValue() + 25));
        L26:
            throw new GeneralSecurityException("keySizeBytes needs to be at least derivedAesGcmKeySizeBytes, i.e., " + this.f41329b);
        L28:
            throw new GeneralSecurityException("ciphertextSegmentSizeBytes needs to be set");
        L30:
            throw new GeneralSecurityException("hkdfHashType needs to be set");
        L32:
            throw new GeneralSecurityException("derivedAesGcmKeySizeBytes needs to be set");
        L34:
            throw new GeneralSecurityException("keySizeBytes needs to be set");
        }

        public Builder b(int r3) {
            this.f41331d = Integer.valueOf(r3);
            return this;
        }

        public Builder c(int r3) {
            this.f41329b = Integer.valueOf(r3);
            return this;
        }

        public Builder d(HashType r3) {
            this.f41330c = r3;
            return this;
        }

        public Builder e(int r3) {
            this.f41328a = Integer.valueOf(r3);
            return this;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f41332b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f41333c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f41334d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41335a;

        static {
            f41332b = new HashType("SHA1");
            f41333c = new HashType("SHA256");
            f41334d = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f41335a = r3;
        }

        public String toString() {
            return this.f41335a;
        }
    }

    /* synthetic */ AesGcmHkdfStreamingParameters(Integer r3, Integer r4, HashType r5, Integer r6, g r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder();
    }

    public int c() {
        return this.f41327d.intValue();
    }

    public int d() {
        return this.f41325b.intValue();
    }

    public HashType e() {
        return this.f41326c;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof AesGcmHkdfStreamingParameters) == true) goto L5;
        return false;
    L5:
        AesGcmHkdfStreamingParameters r5 = (AesGcmHkdfStreamingParameters) r4;
        if (r5.f() == f()) goto L8;
    L15:
        return false;
    L8:
        if (r5.d() != d()) goto L15;
        if (r5.e() != e()) goto L15;
        if (r5.c() != c()) goto L15;
        return true;
    }

    public int f() {
        return this.f41324a.intValue();
    }

    public int hashCode() {
        return Objects.hash(new Object[]{AesGcmHkdfStreamingParameters.class, this.f41324a, this.f41325b, this.f41326c, this.f41327d});
    }

    public String toString() {
        return "AesGcmHkdfStreaming Parameters (IKM size: " + this.f41324a + ", " + this.f41325b + "-byte AES GCM key, " + String.valueOf(this.f41326c) + " for HKDF " + this.f41327d + "-byte ciphertexts)";
    }

    private AesGcmHkdfStreamingParameters(Integer r3, Integer r4, HashType r5, Integer r6) {
        this.f41324a = r3;
        this.f41325b = r4;
        this.f41326c = r5;
        this.f41327d = r6;
    }
}
