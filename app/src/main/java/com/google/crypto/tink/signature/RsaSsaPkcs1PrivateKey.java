package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBigInteger;
import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPkcs1PrivateKey extends SignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RsaSsaPkcs1PublicKey f40965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBigInteger f40966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretBigInteger f40967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SecretBigInteger f40968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SecretBigInteger f40969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SecretBigInteger f40970f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SecretBigInteger f40971g;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private RsaSsaPkcs1PublicKey f40972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBigInteger f40973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SecretBigInteger f40974c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private SecretBigInteger f40975d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private SecretBigInteger f40976e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private SecretBigInteger f40977f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private SecretBigInteger f40978g;

        /* synthetic */ Builder(j0 r3) {
            this();
        }

        public RsaSsaPkcs1PrivateKey a() {
            RsaSsaPkcs1PublicKey r3 = this.f40972a;
            if (r3 == null) goto L55;
            if (this.f40974c == null) goto L53;
            if (this.f40975d == null) goto L53;
            if (this.f40973b == null) goto L51;
            if (this.f40976e == null) goto L49;
            if (this.f40977f == null) goto L49;
            if (this.f40978g == null) goto L47;
            BigInteger r4 = r3.h().e();
            BigInteger r5 = this.f40972a.g();
            BigInteger r6 = this.f40974c.b(InsecureSecretKeyAccess.a());
            BigInteger r7 = this.f40975d.b(InsecureSecretKeyAccess.a());
            BigInteger r8 = this.f40973b.b(InsecureSecretKeyAccess.a());
            BigInteger r9 = this.f40976e.b(InsecureSecretKeyAccess.a());
            BigInteger r10 = this.f40977f.b(InsecureSecretKeyAccess.a());
            BigInteger r11 = this.f40978g.b(InsecureSecretKeyAccess.a());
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
            return new RsaSsaPkcs1PrivateKey(this.f40972a, this.f40974c, this.f40975d, this.f40973b, this.f40976e, this.f40977f, this.f40978g, null);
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
            this.f40978g = r3;
            return this;
        }

        public Builder c(SecretBigInteger r3, SecretBigInteger r4) {
            this.f40976e = r3;
            this.f40977f = r4;
            return this;
        }

        public Builder d(SecretBigInteger r3, SecretBigInteger r4) {
            this.f40974c = r3;
            this.f40975d = r4;
            return this;
        }

        public Builder e(SecretBigInteger r3) {
            this.f40973b = r3;
            return this;
        }

        public Builder f(RsaSsaPkcs1PublicKey r3) {
            this.f40972a = r3;
            return this;
        }

        private Builder() {
            this.f40972a = null;
            this.f40973b = null;
            this.f40974c = null;
            this.f40975d = null;
            this.f40976e = null;
            this.f40977f = null;
            this.f40978g = null;
        }
    }

    /* synthetic */ RsaSsaPkcs1PrivateKey(RsaSsaPkcs1PublicKey r3, SecretBigInteger r4, SecretBigInteger r5, SecretBigInteger r6, SecretBigInteger r7, SecretBigInteger r8, SecretBigInteger r9, j0 r10) {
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
        return this.f40971g;
    }

    public RsaSsaPkcs1Parameters h() {
        return this.f40965a.h();
    }

    public SecretBigInteger i() {
        return this.f40969e;
    }

    public SecretBigInteger j() {
        return this.f40970f;
    }

    public SecretBigInteger k() {
        return this.f40967c;
    }

    public SecretBigInteger l() {
        return this.f40968d;
    }

    public SecretBigInteger m() {
        return this.f40966b;
    }

    public RsaSsaPkcs1PublicKey n() {
        return this.f40965a;
    }

    private RsaSsaPkcs1PrivateKey(RsaSsaPkcs1PublicKey r3, SecretBigInteger r4, SecretBigInteger r5, SecretBigInteger r6, SecretBigInteger r7, SecretBigInteger r8, SecretBigInteger r9) {
        this.f40965a = r3;
        this.f40967c = r4;
        this.f40968d = r5;
        this.f40966b = r6;
        this.f40969e = r7;
        this.f40970f = r8;
        this.f40971g = r9;
    }
}
