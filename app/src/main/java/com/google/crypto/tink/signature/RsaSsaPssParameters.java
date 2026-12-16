package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPssParameters extends SignatureParameters {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f40992g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f40994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Variant f40995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashType f40996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashType f40997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f40998f;

    public static final class Builder {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final BigInteger f40999g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final BigInteger f41000h = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f41001a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f41002b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashType f41003c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private HashType f41004d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f41005e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Variant f41006f;

        static {
            BigInteger r3 = BigInteger.valueOf(2);
            f40999g = r3;
            f41000h = r3.pow(256);
        }

        /* synthetic */ Builder(o0 r3) {
            this();
        }

        private void h(BigInteger r3) {
            int r4 = r3.compareTo(RsaSsaPssParameters.f40992g);
            if (r4 == 0) goto L17;
            if (r4 < 0) goto L16;
            if (r3.mod(f40999g).equals(BigInteger.ZERO) == true) goto L14;
            if (r3.compareTo(f41000h) > 0) goto L12;
            return;
        L12:
            throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
        L14:
            throw new InvalidAlgorithmParameterException("Invalid public exponent");
        L16:
            throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
        }

        public RsaSsaPssParameters a() {
            Integer r3 = this.f41001a;
            if (r3 == null) goto L35;
            if (this.f41002b == null) goto L33;
            if (this.f41003c == null) goto L31;
            if (this.f41004d == null) goto L29;
            if (this.f41006f == null) goto L27;
            if (this.f41005e == null) goto L25;
            if (r3.intValue() < 2048) goto L23;
            if (this.f41003c != this.f41004d) goto L21;
            h(this.f41002b);
            return new RsaSsaPssParameters(this.f41001a.intValue(), this.f41002b, this.f41006f, this.f41003c, this.f41004d, this.f41005e.intValue(), null);
        L21:
            throw new GeneralSecurityException("MGF1 hash is different from signature hash");
        L23:
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least %d bits", new Object[]{this.f41001a, 2048}));
        L25:
            throw new GeneralSecurityException("salt length is not set");
        L27:
            throw new GeneralSecurityException("variant is not set");
        L29:
            throw new GeneralSecurityException("mgf1 hash type is not set");
        L31:
            throw new GeneralSecurityException("signature hash type is not set");
        L33:
            throw new GeneralSecurityException("publicExponent is not set");
        L35:
            throw new GeneralSecurityException("key size is not set");
        }

        public Builder b(HashType r3) {
            this.f41004d = r3;
            return this;
        }

        public Builder c(int r3) {
            this.f41001a = Integer.valueOf(r3);
            return this;
        }

        public Builder d(BigInteger r3) {
            this.f41002b = r3;
            return this;
        }

        public Builder e(int r3) {
            if (r3 < 0) goto L6;
            this.f41005e = Integer.valueOf(r3);
            return this;
        L6:
            throw new GeneralSecurityException(String.format("Invalid salt length in bytes %d; salt length must be positive", new Object[]{Integer.valueOf(r3)}));
        }

        public Builder f(HashType r3) {
            this.f41003c = r3;
            return this;
        }

        public Builder g(Variant r3) {
            this.f41006f = r3;
            return this;
        }

        private Builder() {
            this.f41001a = null;
            this.f41002b = RsaSsaPssParameters.f40992g;
            this.f41003c = null;
            this.f41004d = null;
            this.f41005e = null;
            this.f41006f = Variant.f41014e;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f41007b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f41008c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f41009d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41010a;

        static {
            f41007b = new HashType("SHA256");
            f41008c = new HashType("SHA384");
            f41009d = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f41010a = r3;
        }

        public String toString() {
            return this.f41010a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f41011b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f41012c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f41013d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Variant f41014e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f41015a;

        static {
            f41011b = new Variant("TINK");
            f41012c = new Variant("CRUNCHY");
            f41013d = new Variant("LEGACY");
            f41014e = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f41015a = r3;
        }

        public String toString() {
            return this.f41015a;
        }
    }

    static {
        f40992g = BigInteger.valueOf(65537);
    }

    /* synthetic */ RsaSsaPssParameters(int r3, BigInteger r4, Variant r5, HashType r6, HashType r7, int r8, o0 r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f40995c == Variant.f41014e) goto L6;
        return true;
    L6:
        return false;
    }

    public HashType c() {
        return this.f40997e;
    }

    public int d() {
        return this.f40993a;
    }

    public BigInteger e() {
        return this.f40994b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof RsaSsaPssParameters) == true) goto L5;
        return false;
    L5:
        RsaSsaPssParameters r5 = (RsaSsaPssParameters) r4;
        if (r5.d() == d()) goto L8;
    L19:
        return false;
    L8:
        if (Objects.equals(r5.e(), e()) == false) goto L19;
        if (Objects.equals(r5.h(), h()) == false) goto L19;
        if (Objects.equals(r5.g(), g()) == false) goto L19;
        if (Objects.equals(r5.c(), c()) == false) goto L19;
        if (r5.f() != f()) goto L19;
        return true;
    }

    public int f() {
        return this.f40998f;
    }

    public HashType g() {
        return this.f40996d;
    }

    public Variant h() {
        return this.f40995c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{RsaSsaPssParameters.class, Integer.valueOf(this.f40993a), this.f40994b, this.f40995c, this.f40996d, this.f40997e, Integer.valueOf(this.f40998f)});
    }

    public String toString() {
        return "RSA SSA PSS Parameters (variant: " + String.valueOf(this.f40995c) + ", signature hashType: " + String.valueOf(this.f40996d) + ", mgf1 hashType: " + String.valueOf(this.f40997e) + ", saltLengthBytes: " + this.f40998f + ", publicExponent: " + String.valueOf(this.f40994b) + ", and " + this.f40993a + "-bit modulus)";
    }

    private RsaSsaPssParameters(int r3, BigInteger r4, Variant r5, HashType r6, HashType r7, int r8) {
        this.f40993a = r3;
        this.f40994b = r4;
        this.f40995c = r5;
        this.f40996d = r6;
        this.f40997e = r7;
        this.f40998f = r8;
    }
}
