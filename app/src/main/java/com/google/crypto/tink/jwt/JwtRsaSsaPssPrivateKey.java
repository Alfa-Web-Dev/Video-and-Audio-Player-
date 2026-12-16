package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.util.SecretBigInteger;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPssPrivateKey extends JwtSignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPssPublicKey f39368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RsaSsaPssPrivateKey f39369b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional f39370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional f39371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional f39372c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional f39373d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Optional f39374e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Optional f39375f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Optional f39376g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Optional f39377h;

        /* synthetic */ Builder(m1 r3) {
            this();
        }

        public JwtRsaSsaPssPrivateKey a() {
            if (this.f39370a.isPresent() == false) goto L49;
            m1 r3 = null;
            if (this.f39377h.isPresent() == false) goto L27;
            if (this.f39372c.isPresent() == true) goto L25;
            if (this.f39373d.isPresent() == true) goto L25;
            if (this.f39371b.isPresent() == true) goto L25;
            if (this.f39374e.isPresent() == true) goto L25;
            if (this.f39375f.isPresent() == true) goto L25;
            if (this.f39376g.isPresent() == true) goto L25;
            if (((RsaSsaPssPrivateKey) this.f39377h.get()).n().f(((JwtRsaSsaPssPublicKey) this.f39370a.get()).h()) == false) goto L23;
            return new JwtRsaSsaPssPrivateKey((JwtRsaSsaPssPublicKey) this.f39370a.get(), (RsaSsaPssPrivateKey) this.f39377h.get(), r3);
        L23:
            throw new GeneralSecurityException("public key does not match the private key");
        L25:
            throw new GeneralSecurityException("Cannot build with a RSA SSA PSS private key and other private key components");
        L27:
            if (this.f39372c.isPresent() == false) goto L47;
            if (this.f39373d.isPresent() == false) goto L47;
            if (this.f39371b.isPresent() == false) goto L45;
            if (this.f39374e.isPresent() == false) goto L43;
            if (this.f39375f.isPresent() == false) goto L43;
            if (this.f39376g.isPresent() == false) goto L41;
            return new JwtRsaSsaPssPrivateKey((JwtRsaSsaPssPublicKey) this.f39370a.get(), RsaSsaPssPrivateKey.f().f(((JwtRsaSsaPssPublicKey) this.f39370a.get()).h()).d((SecretBigInteger) this.f39372c.get(), (SecretBigInteger) this.f39373d.get()).e((SecretBigInteger) this.f39371b.get()).c((SecretBigInteger) this.f39374e.get(), (SecretBigInteger) this.f39375f.get()).b((SecretBigInteger) this.f39376g.get()).a(), r3);
        L41:
            throw new GeneralSecurityException("Cannot build without CRT coefficient");
        L43:
            throw new GeneralSecurityException("Cannot build without prime exponents");
        L45:
            throw new GeneralSecurityException("Cannot build without private exponent");
        L47:
            throw new GeneralSecurityException("Cannot build without prime factors");
        L49:
            throw new GeneralSecurityException("Cannot build without a RSA SSA PSS public key");
        }

        public Builder b(SecretBigInteger r3) {
            this.f39376g = Optional.of(r3);
            return this;
        }

        public Builder c(SecretBigInteger r3, SecretBigInteger r4) {
            this.f39374e = Optional.of(r3);
            this.f39375f = Optional.of(r4);
            return this;
        }

        public Builder d(SecretBigInteger r3, SecretBigInteger r4) {
            this.f39372c = Optional.of(r3);
            this.f39373d = Optional.of(r4);
            return this;
        }

        public Builder e(SecretBigInteger r3) {
            this.f39371b = Optional.of(r3);
            return this;
        }

        public Builder f(JwtRsaSsaPssPublicKey r3) {
            this.f39370a = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39370a = Optional.empty();
            this.f39371b = Optional.empty();
            this.f39372c = Optional.empty();
            this.f39373d = Optional.empty();
            this.f39374e = Optional.empty();
            this.f39375f = Optional.empty();
            this.f39376g = Optional.empty();
            this.f39377h = Optional.empty();
        }
    }

    /* synthetic */ JwtRsaSsaPssPrivateKey(JwtRsaSsaPssPublicKey r3, RsaSsaPssPrivateKey r4, m1 r5) {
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
        return this.f39369b.g();
    }

    public JwtRsaSsaPssParameters g() {
        return this.f39368a.g();
    }

    public SecretBigInteger h() {
        return this.f39369b.i();
    }

    public SecretBigInteger i() {
        return this.f39369b.j();
    }

    public SecretBigInteger j() {
        return this.f39369b.k();
    }

    public SecretBigInteger k() {
        return this.f39369b.l();
    }

    public SecretBigInteger l() {
        return this.f39369b.m();
    }

    public JwtRsaSsaPssPublicKey m() {
        return this.f39368a;
    }

    public RsaSsaPssPrivateKey n() {
        return this.f39369b;
    }

    private JwtRsaSsaPssPrivateKey(JwtRsaSsaPssPublicKey r3, RsaSsaPssPrivateKey r4) {
        this.f39368a = r3;
        this.f39369b = r4;
    }
}
