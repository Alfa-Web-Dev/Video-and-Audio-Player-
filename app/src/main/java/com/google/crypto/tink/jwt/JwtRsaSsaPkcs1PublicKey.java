package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1Parameters;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.Base64;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPkcs1PublicKey extends JwtSignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPkcs1Parameters f39335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RsaSsaPkcs1PublicKey f39336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional f39337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional f39338d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional f39339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional f39340b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional f39341c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional f39342d;

        /* synthetic */ Builder(h1 r3) {
            this();
        }

        private Optional b() {
            if (((JwtRsaSsaPkcs1Parameters) this.f39339a.get()).d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.f39321b) == false) goto L11;
            if (this.f39342d.isPresent() == true) goto L9;
            return Optional.of(Base64.j(ByteBuffer.allocate(4).putInt(((Integer) this.f39341c.get()).intValue()).array()));
        L9:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
        L11:
            if (((JwtRsaSsaPkcs1Parameters) this.f39339a.get()).d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.f39323d) == false) goto L19;
            if (this.f39342d.isPresent() == false) goto L17;
            return this.f39342d;
        L17:
            throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
        L19:
            if (((JwtRsaSsaPkcs1Parameters) this.f39339a.get()).d().equals(JwtRsaSsaPkcs1Parameters.KidStrategy.f39322c) == false) goto L27;
            if (this.f39342d.isPresent() == true) goto L25;
            return Optional.empty();
        L25:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
        L27:
            throw new IllegalStateException("Unknown kid strategy");
        }

        public JwtRsaSsaPkcs1PublicKey a() {
            if (this.f39339a.isPresent() == false) goto L25;
            if (this.f39340b.isPresent() == false) goto L23;
            RsaSsaPkcs1PublicKey r4 = JwtRsaSsaPkcs1PublicKey.d((JwtRsaSsaPkcs1Parameters) this.f39339a.get(), (BigInteger) this.f39340b.get());
            if (((JwtRsaSsaPkcs1Parameters) this.f39339a.get()).a() == false) goto L14;
            if (this.f39341c.isPresent() == true) goto L14;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L14:
            if (((JwtRsaSsaPkcs1Parameters) this.f39339a.get()).a() == true) goto L21;
            if (this.f39341c.isPresent() == false) goto L21;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L21:
            return new JwtRsaSsaPkcs1PublicKey((JwtRsaSsaPkcs1Parameters) this.f39339a.get(), r4, this.f39341c, b(), null);
        L23:
            throw new GeneralSecurityException("Cannot build without modulus");
        L25:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder c(String r3) {
            this.f39342d = Optional.of(r3);
            return this;
        }

        public Builder d(Integer r3) {
            this.f39341c = Optional.of(r3);
            return this;
        }

        public Builder e(BigInteger r3) {
            this.f39340b = Optional.of(r3);
            return this;
        }

        public Builder f(JwtRsaSsaPkcs1Parameters r3) {
            this.f39339a = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39339a = Optional.empty();
            this.f39340b = Optional.empty();
            this.f39341c = Optional.empty();
            this.f39342d = Optional.empty();
        }
    }

    /* synthetic */ JwtRsaSsaPkcs1PublicKey(JwtRsaSsaPkcs1Parameters r3, RsaSsaPkcs1PublicKey r4, Optional r5, Optional r6, h1 r7) {
        this(r3, r4, r5, r6);
    }

    static /* bridge */ /* synthetic */ RsaSsaPkcs1PublicKey d(JwtRsaSsaPkcs1Parameters r3, BigInteger r4) {
        return k(r3, r4);
    }

    public static Builder e() {
        return new Builder(null);
    }

    private static RsaSsaPkcs1Parameters.HashType f(JwtRsaSsaPkcs1Parameters.Algorithm r3) {
        if (r3.equals(JwtRsaSsaPkcs1Parameters.Algorithm.f39311b) == false) goto L7;
        return RsaSsaPkcs1Parameters.HashType.f40956b;
    L7:
        if (r3.equals(JwtRsaSsaPkcs1Parameters.Algorithm.f39312c) == false) goto L11;
        return RsaSsaPkcs1Parameters.HashType.f40957c;
    L11:
        if (r3.equals(JwtRsaSsaPkcs1Parameters.Algorithm.f39313d) == false) goto L15;
        return RsaSsaPkcs1Parameters.HashType.f40958d;
    L15:
        throw new GeneralSecurityException("unknown algorithm " + String.valueOf(r3));
    }

    private static RsaSsaPkcs1PublicKey k(JwtRsaSsaPkcs1Parameters r3, BigInteger r4) {
        RsaSsaPkcs1Parameters r5 = RsaSsaPkcs1Parameters.b().c(r3.e()).d(r3.f()).b(f(r3.c())).e(RsaSsaPkcs1Parameters.Variant.f40963e).a();
        return RsaSsaPkcs1PublicKey.e().e(r5).d(r4).a();
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.f39337c.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return i();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey
    public /* bridge */ /* synthetic */ JwtSignatureParameters c() {
        return i();
    }

    public Optional g() {
        return this.f39338d;
    }

    public BigInteger h() {
        return this.f39336b.g();
    }

    public JwtRsaSsaPkcs1Parameters i() {
        return this.f39335a;
    }

    public RsaSsaPkcs1PublicKey j() {
        return this.f39336b;
    }

    private JwtRsaSsaPkcs1PublicKey(JwtRsaSsaPkcs1Parameters r3, RsaSsaPkcs1PublicKey r4, Optional r5, Optional r6) {
        this.f39335a = r3;
        this.f39336b = r4;
        this.f39337c = r5;
        this.f39338d = r6;
    }
}
