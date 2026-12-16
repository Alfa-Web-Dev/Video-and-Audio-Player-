package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPkcs1Parameters extends SignatureParameters {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f40945e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f40946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f40947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Variant f40948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashType f40949d;

    public static final class Builder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final BigInteger f40950e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final BigInteger f40951f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f40952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f40953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashType f40954c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Variant f40955d;

        static {
            BigInteger r3 = BigInteger.valueOf(2);
            f40950e = r3;
            f40951f = r3.pow(256);
        }

        /* synthetic */ Builder(i0 r3) {
            this();
        }

        private void f(BigInteger r3) {
            int r4 = r3.compareTo(RsaSsaPkcs1Parameters.f40945e);
            if (r4 == 0) goto L17;
            if (r4 < 0) goto L16;
            if (r3.mod(f40950e).equals(BigInteger.ZERO) == true) goto L14;
            if (r3.compareTo(f40951f) > 0) goto L12;
            return;
        L12:
            throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
        L14:
            throw new InvalidAlgorithmParameterException("Invalid public exponent");
        L16:
            throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
        }

        public RsaSsaPkcs1Parameters a() {
            Integer r3 = this.f40952a;
            if (r3 == null) goto L23;
            if (this.f40953b == null) goto L21;
            if (this.f40954c == null) goto L19;
            if (this.f40955d == null) goto L17;
            if (r3.intValue() < 2048) goto L15;
            f(this.f40953b);
            return new RsaSsaPkcs1Parameters(this.f40952a.intValue(), this.f40953b, this.f40955d, this.f40954c, null);
        L15:
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 2048 bits", new Object[]{this.f40952a}));
        L17:
            throw new GeneralSecurityException("variant is not set");
        L19:
            throw new GeneralSecurityException("hash type is not set");
        L21:
            throw new GeneralSecurityException("publicExponent is not set");
        L23:
            throw new GeneralSecurityException("key size is not set");
        }

        public Builder b(HashType r3) {
            this.f40954c = r3;
            return this;
        }

        public Builder c(int r3) {
            this.f40952a = Integer.valueOf(r3);
            return this;
        }

        public Builder d(BigInteger r3) {
            this.f40953b = r3;
            return this;
        }

        public Builder e(Variant r3) {
            this.f40955d = r3;
            return this;
        }

        private Builder() {
            this.f40952a = null;
            this.f40953b = RsaSsaPkcs1Parameters.f40945e;
            this.f40954c = null;
            this.f40955d = Variant.f40963e;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f40956b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f40957c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f40958d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40959a;

        static {
            f40956b = new HashType("SHA256");
            f40957c = new HashType("SHA384");
            f40958d = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f40959a = r3;
        }

        public String toString() {
            return this.f40959a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f40960b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f40961c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f40962d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Variant f40963e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40964a;

        static {
            f40960b = new Variant("TINK");
            f40961c = new Variant("CRUNCHY");
            f40962d = new Variant("LEGACY");
            f40963e = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f40964a = r3;
        }

        public String toString() {
            return this.f40964a;
        }
    }

    static {
        f40945e = BigInteger.valueOf(65537);
    }

    /* synthetic */ RsaSsaPkcs1Parameters(int r3, BigInteger r4, Variant r5, HashType r6, i0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f40948c == Variant.f40963e) goto L6;
        return true;
    L6:
        return false;
    }

    public HashType c() {
        return this.f40949d;
    }

    public int d() {
        return this.f40946a;
    }

    public BigInteger e() {
        return this.f40947b;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof RsaSsaPkcs1Parameters) == true) goto L5;
        return false;
    L5:
        RsaSsaPkcs1Parameters r5 = (RsaSsaPkcs1Parameters) r4;
        if (r5.d() == d()) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equals(r5.e(), e()) == false) goto L15;
        if (r5.f() != f()) goto L15;
        if (r5.c() != c()) goto L15;
        return true;
    }

    public Variant f() {
        return this.f40948c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{RsaSsaPkcs1Parameters.class, Integer.valueOf(this.f40946a), this.f40947b, this.f40948c, this.f40949d});
    }

    public String toString() {
        return "RSA SSA PKCS1 Parameters (variant: " + String.valueOf(this.f40948c) + ", hashType: " + String.valueOf(this.f40949d) + ", publicExponent: " + String.valueOf(this.f40947b) + ", and " + this.f40946a + "-bit modulus)";
    }

    private RsaSsaPkcs1Parameters(int r3, BigInteger r4, Variant r5, HashType r6) {
        this.f40946a = r3;
        this.f40947b = r4;
        this.f40948c = r5;
        this.f40949d = r6;
    }
}
