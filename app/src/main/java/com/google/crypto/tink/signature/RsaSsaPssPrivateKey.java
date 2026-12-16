package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBigInteger;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPssPrivateKey extends SignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RsaSsaPssPublicKey f41016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBigInteger f41017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretBigInteger f41018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SecretBigInteger f41019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SecretBigInteger f41020e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SecretBigInteger f41021f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SecretBigInteger f41022g;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RsaSsaPssPublicKey f41023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBigInteger f41024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SecretBigInteger f41025c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private SecretBigInteger f41026d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private SecretBigInteger f41027e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SecretBigInteger f41028f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private SecretBigInteger f41029g;

        /* synthetic */ Builder(p0 r3) {
            this();
        }

        public RsaSsaPssPrivateKey a() {
            RsaSsaPssPublicKey r3 = this.f41023a;
            if (r3 == null) goto L55;
            if (this.f41025c == null) goto L53;
            if (this.f41026d == null) goto L53;
            if (this.f41024b == null) goto L51;
            if (this.f41027e == null) goto L49;
            if (this.f41028f == null) goto L49;
            if (this.f41029g == null) goto L47;
            BigInteger r4 = r3.h().e();
            BigInteger r5 = this.f41023a.g();
            BigInteger r6 = this.f41025c.b(InsecureSecretKeyAccess.a());
            BigInteger r7 = this.f41026d.b(InsecureSecretKeyAccess.a());
            BigInteger r8 = this.f41024b.b(InsecureSecretKeyAccess.a());
            BigInteger r9 = this.f41027e.b(InsecureSecretKeyAccess.a());
            BigInteger r10 = this.f41028f.b(InsecureSecretKeyAccess.a());
            BigInteger r11 = this.f41029g.b(InsecureSecretKeyAccess.a());
            if (r6.isProbablePrime(10) == false) goto L45;
            if (r7.isProbablePrime(10) == false) goto L43;
            if (r6.multiply(r7).equals(r5) == false) goto L41;
            BigInteger r12 = BigInteger.ONE;
            BigInteger r13 = r6.subtract(r12);
            BigInteger r14 = r7.subtract(r12);
            BigInteger r15 = r13.divide(r13.gcd(r14)).multiply(r14);
            if (r4.multiply(r8).mod(r15).equals(r12) == false) goto L39;
            if (r4.multiply(r9).mod(r13).equals(r12) == false) goto L37;
            if (r4.multiply(r10).mod(r14).equals(r12) == false) goto L35;
            if (r7.multiply(r11).mod(r6).equals(r12) == false) goto L33;
            return new RsaSsaPssPrivateKey(this.f41023a, this.f41025c, this.f41026d, this.f41024b, this.f41027e, this.f41028f, this.f41029g, null);
        L33:
            throw new GeneralSecurityException("qInv is invalid.");
        L35:
            throw new GeneralSecurityException("dQ is invalid.");
        L37:
            throw new GeneralSecurityException("dP is invalid.");
        L39:
            throw new GeneralSecurityException("D is invalid.");
        L41:
            throw new GeneralSecurityException("Prime p times prime q is not equal to the public key's modulus");
        L43:
            throw new GeneralSecurityException("q is not a prime");
        L45:
            throw new GeneralSecurityException("p is not a prime");
        L47:
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        L49:
            throw new GeneralSecurityException("Cannot build without prime exponents");
        L51:
            throw new GeneralSecurityException("Cannot build without private exponent");
        L53:
            throw new GeneralSecurityException("Cannot build without prime factors");
        L55:
            throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
        }

        public Builder b(SecretBigInteger r3) {
            this.f41029g = r3;
            return this;
        }

        public Builder c(SecretBigInteger r3, SecretBigInteger r4) {
            this.f41027e = r3;
            this.f41028f = r4;
            return this;
        }

        public Builder d(SecretBigInteger r3, SecretBigInteger r4) {
            this.f41025c = r3;
            this.f41026d = r4;
            return this;
        }

        public Builder e(SecretBigInteger r3) {
            this.f41024b = r3;
            return this;
        }

        public Builder f(RsaSsaPssPublicKey r3) {
            this.f41023a = r3;
            return this;
        }

        private Builder() {
            this.f41023a = null;
            this.f41024b = null;
            this.f41025c = null;
            this.f41026d = null;
            this.f41027e = null;
            this.f41028f = null;
            this.f41029g = null;
        }
    }

    /* synthetic */ RsaSsaPssPrivateKey(RsaSsaPssPublicKey r3, SecretBigInteger r4, SecretBigInteger r5, SecretBigInteger r6, SecretBigInteger r7, SecretBigInteger r8, SecretBigInteger r9, p0 r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public static Builder f() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return h();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignaturePublicKey e() {
        return n();
    }

    public SecretBigInteger g() {
        return this.f41022g;
    }

    public RsaSsaPssParameters h() {
        return this.f41016a.h();
    }

    public SecretBigInteger i() {
        return this.f41020e;
    }

    public SecretBigInteger j() {
        return this.f41021f;
    }

    public SecretBigInteger k() {
        return this.f41018c;
    }

    public SecretBigInteger l() {
        return this.f41019d;
    }

    public SecretBigInteger m() {
        return this.f41017b;
    }

    public RsaSsaPssPublicKey n() {
        return this.f41016a;
    }

    private RsaSsaPssPrivateKey(RsaSsaPssPublicKey r3, SecretBigInteger r4, SecretBigInteger r5, SecretBigInteger r6, SecretBigInteger r7, SecretBigInteger r8, SecretBigInteger r9) {
        this.f41016a = r3;
        this.f41018c = r4;
        this.f41019d = r5;
        this.f41017b = r6;
        this.f41020e = r7;
        this.f41021f = r8;
        this.f41022g = r9;
    }
}
