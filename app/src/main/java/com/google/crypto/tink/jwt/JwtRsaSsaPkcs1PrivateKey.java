package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.util.SecretBigInteger;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPkcs1PrivateKey extends JwtSignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPkcs1PublicKey f39325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RsaSsaPkcs1PrivateKey f39326b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional f39327a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional f39328b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional f39329c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional f39330d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Optional f39331e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Optional f39332f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Optional f39333g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Optional f39334h;

        /* synthetic */ Builder(g1 r3) {
            this();
        }

        public JwtRsaSsaPkcs1PrivateKey a() {
            if (this.f39327a.isPresent() == false) goto L49;
            g1 r3 = null;
            if (this.f39334h.isPresent() == false) goto L27;
            if (this.f39329c.isPresent() == true) goto L25;
            if (this.f39330d.isPresent() == true) goto L25;
            if (this.f39328b.isPresent() == true) goto L25;
            if (this.f39331e.isPresent() == true) goto L25;
            if (this.f39332f.isPresent() == true) goto L25;
            if (this.f39333g.isPresent() == true) goto L25;
            if (((RsaSsaPkcs1PrivateKey) this.f39334h.get()).n().f(((JwtRsaSsaPkcs1PublicKey) this.f39327a.get()).j()) == false) goto L23;
            return new JwtRsaSsaPkcs1PrivateKey((JwtRsaSsaPkcs1PublicKey) this.f39327a.get(), (RsaSsaPkcs1PrivateKey) this.f39334h.get(), r3);
        L23:
            throw new GeneralSecurityException("public key does not match the private key");
        L25:
            throw new GeneralSecurityException("Cannot build with a RSA SSA PKCS1 private key and other private key components");
        L27:
            if (this.f39329c.isPresent() == false) goto L47;
            if (this.f39330d.isPresent() == false) goto L47;
            if (this.f39328b.isPresent() == false) goto L45;
            if (this.f39331e.isPresent() == false) goto L43;
            if (this.f39332f.isPresent() == false) goto L43;
            if (this.f39333g.isPresent() == false) goto L41;
            return new JwtRsaSsaPkcs1PrivateKey((JwtRsaSsaPkcs1PublicKey) this.f39327a.get(), RsaSsaPkcs1PrivateKey.f().f(((JwtRsaSsaPkcs1PublicKey) this.f39327a.get()).j()).d((SecretBigInteger) this.f39329c.get(), (SecretBigInteger) this.f39330d.get()).e((SecretBigInteger) this.f39328b.get()).c((SecretBigInteger) this.f39331e.get(), (SecretBigInteger) this.f39332f.get()).b((SecretBigInteger) this.f39333g.get()).a(), r3);
        L41:
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        L43:
            throw new GeneralSecurityException("Cannot build without prime exponents");
        L45:
            throw new GeneralSecurityException("Cannot build without private exponent");
        L47:
            throw new GeneralSecurityException("Cannot build without prime factors");
        L49:
            throw new GeneralSecurityException("Cannot build without a RSA SSA PKCS1 public key");
        }

        public Builder b(SecretBigInteger r3) {
            this.f39333g = Optional.of(r3);
            return this;
        }

        public Builder c(SecretBigInteger r3, SecretBigInteger r4) {
            this.f39331e = Optional.of(r3);
            this.f39332f = Optional.of(r4);
            return this;
        }

        public Builder d(SecretBigInteger r3, SecretBigInteger r4) {
            this.f39329c = Optional.of(r3);
            this.f39330d = Optional.of(r4);
            return this;
        }

        public Builder e(SecretBigInteger r3) {
            this.f39328b = Optional.of(r3);
            return this;
        }

        public Builder f(JwtRsaSsaPkcs1PublicKey r3) {
            this.f39327a = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39327a = Optional.empty();
            this.f39328b = Optional.empty();
            this.f39329c = Optional.empty();
            this.f39330d = Optional.empty();
            this.f39331e = Optional.empty();
            this.f39332f = Optional.empty();
            this.f39333g = Optional.empty();
            this.f39334h = Optional.empty();
        }
    }

    /* synthetic */ JwtRsaSsaPkcs1PrivateKey(JwtRsaSsaPkcs1PublicKey r3, RsaSsaPkcs1PrivateKey r4, g1 r5) {
        this(r3, r4);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    public /* bridge */ /* synthetic */ JwtSignatureParameters c() {
        return g();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    public /* bridge */ /* synthetic */ JwtSignaturePublicKey d() {
        return m();
    }

    public SecretBigInteger f() {
        return this.f39326b.g();
    }

    public JwtRsaSsaPkcs1Parameters g() {
        return this.f39325a.i();
    }

    public SecretBigInteger h() {
        return this.f39326b.i();
    }

    public SecretBigInteger i() {
        return this.f39326b.j();
    }

    public SecretBigInteger j() {
        return this.f39326b.k();
    }

    public SecretBigInteger k() {
        return this.f39326b.l();
    }

    public SecretBigInteger l() {
        return this.f39326b.m();
    }

    public JwtRsaSsaPkcs1PublicKey m() {
        return this.f39325a;
    }

    public RsaSsaPkcs1PrivateKey n() {
        return this.f39326b;
    }

    private JwtRsaSsaPkcs1PrivateKey(JwtRsaSsaPkcs1PublicKey r3, RsaSsaPkcs1PrivateKey r4) {
        this.f39325a = r3;
        this.f39326b = r4;
    }
}
