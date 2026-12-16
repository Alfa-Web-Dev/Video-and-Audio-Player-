package com.google.crypto.tink.hybrid;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class HpkeParameters extends HybridParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KemId f38874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KdfId f38875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AeadId f38876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Variant f38877d;

    @Immutable
    public static final class AeadId extends AlgorithmIdentifier {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final AeadId f38878c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final AeadId f38879d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final AeadId f38880e = null;

        static {
            f38878c = new AeadId("AES_128_GCM", 1);
            f38879d = new AeadId("AES_256_GCM", 2);
            f38880e = new AeadId("CHACHA20_POLY1305", 3);
        }

        private AeadId(String r3, int r4) {
            super(r3, r4, null);
        }

        @Override // com.google.crypto.tink.hybrid.HpkeParameters.AlgorithmIdentifier
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    @Immutable
    private static class AlgorithmIdentifier {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f38881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final int f38882b;

        /* synthetic */ AlgorithmIdentifier(String r3, int r4, f r5) {
            this(r3, r4);
        }

        public String toString() {
            return String.format("%s(0x%04x)", new Object[]{this.f38881a, Integer.valueOf(this.f38882b)});
        }

        private AlgorithmIdentifier(String r3, int r4) {
            this.f38881a = r3;
            this.f38882b = r4;
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private KemId f38883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private KdfId f38884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private AeadId f38885c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Variant f38886d;

        /* synthetic */ Builder(f r3) {
            this();
        }

        public HpkeParameters a() {
            KemId r3 = this.f38883a;
            if (r3 == null) goto L26;
            if (this.f38884b == null) goto L24;
            if (this.f38885c == null) goto L22;
            if (this.f38886d == null) goto L20;
            if (r3.equals(KemId.f38894g) == false) goto L18;
            if (this.f38884b.equals(KdfId.f38887c) == true) goto L18;
            throw new GeneralSecurityException("Only SHA256 KDF is supported with X-Wing KEM");
        L18:
            return new HpkeParameters(this.f38883a, this.f38884b, this.f38885c, this.f38886d, null);
        L20:
            throw new GeneralSecurityException("HPKE variant is not set");
        L22:
            throw new GeneralSecurityException("HPKE AEAD parameter is not set");
        L24:
            throw new GeneralSecurityException("HPKE KDF parameter is not set");
        L26:
            throw new GeneralSecurityException("HPKE KEM parameter is not set");
        }

        public Builder b(AeadId r3) {
            this.f38885c = r3;
            return this;
        }

        public Builder c(KdfId r3) {
            this.f38884b = r3;
            return this;
        }

        public Builder d(KemId r3) {
            this.f38883a = r3;
            return this;
        }

        public Builder e(Variant r3) {
            this.f38886d = r3;
            return this;
        }

        private Builder() {
            this.f38883a = null;
            this.f38884b = null;
            this.f38885c = null;
            this.f38886d = Variant.f38897d;
        }
    }

    @Immutable
    public static final class KdfId extends AlgorithmIdentifier {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KdfId f38887c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KdfId f38888d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final KdfId f38889e = null;

        static {
            f38887c = new KdfId("HKDF_SHA256", 1);
            f38888d = new KdfId("HKDF_SHA384", 2);
            f38889e = new KdfId("HKDF_SHA512", 3);
        }

        private KdfId(String r3, int r4) {
            super(r3, r4, null);
        }

        @Override // com.google.crypto.tink.hybrid.HpkeParameters.AlgorithmIdentifier
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    @Immutable
    public static final class KemId extends AlgorithmIdentifier {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KemId f38890c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KemId f38891d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final KemId f38892e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final KemId f38893f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final KemId f38894g = null;

        static {
            f38890c = new KemId("DHKEM_P256_HKDF_SHA256", 16);
            f38891d = new KemId("DHKEM_P384_HKDF_SHA384", 17);
            f38892e = new KemId("DHKEM_P521_HKDF_SHA512", 18);
            f38893f = new KemId("DHKEM_X25519_HKDF_SHA256", 32);
            f38894g = new KemId("XWING", 25722);
        }

        private KemId(String r3, int r4) {
            super(r3, r4, null);
        }

        @Override // com.google.crypto.tink.hybrid.HpkeParameters.AlgorithmIdentifier
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38895b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38896c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38897d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38898a;

        static {
            f38895b = new Variant("TINK");
            f38896c = new Variant("CRUNCHY");
            f38897d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38898a = r3;
        }

        public String toString() {
            return this.f38898a;
        }
    }

    /* synthetic */ HpkeParameters(KemId r3, KdfId r4, AeadId r5, Variant r6, f r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38877d == Variant.f38897d) goto L6;
        return true;
    L6:
        return false;
    }

    public AeadId c() {
        return this.f38876c;
    }

    public KdfId d() {
        return this.f38875b;
    }

    public KemId e() {
        return this.f38874a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof HpkeParameters) == true) goto L5;
        return false;
    L5:
        HpkeParameters r5 = (HpkeParameters) r4;
        if (this.f38874a == r5.f38874a) goto L8;
    L15:
        return false;
    L8:
        if (this.f38875b != r5.f38875b) goto L15;
        if (this.f38876c != r5.f38876c) goto L15;
        if (this.f38877d != r5.f38877d) goto L15;
        return true;
    }

    public Variant f() {
        return this.f38877d;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{HpkeParameters.class, this.f38874a, this.f38875b, this.f38876c, this.f38877d});
    }

    public String toString() {
        return "HPKE Parameters (Variant: " + String.valueOf(this.f38877d) + ", KemId: " + String.valueOf(this.f38874a) + ", KdfId: " + String.valueOf(this.f38875b) + ", AeadId: " + String.valueOf(this.f38876c) + ")";
    }

    private HpkeParameters(KemId r3, KdfId r4, AeadId r5, Variant r6) {
        this.f38874a = r3;
        this.f38875b = r4;
        this.f38876c = r5;
        this.f38877d = r6;
    }
}
