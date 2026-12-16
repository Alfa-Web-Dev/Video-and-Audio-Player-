package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.RsaSsaPssParameters;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.Base64;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPssPublicKey extends JwtSignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPssParameters f39378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RsaSsaPssPublicKey f39379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional f39380c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional f39381d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional f39382a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional f39383b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional f39384c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional f39385d;

        /* synthetic */ Builder(n1 r3) {
            this();
        }

        private Optional b() {
            if (((JwtRsaSsaPssParameters) this.f39382a.get()).d().equals(JwtRsaSsaPssParameters.KidStrategy.f39364b) == false) goto L11;
            if (this.f39385d.isPresent() == true) goto L9;
            return Optional.of(Base64.j(ByteBuffer.allocate(4).putInt(((Integer) this.f39384c.get()).intValue()).array()));
        L9:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
        L11:
            if (((JwtRsaSsaPssParameters) this.f39382a.get()).d().equals(JwtRsaSsaPssParameters.KidStrategy.f39366d) == false) goto L19;
            if (this.f39385d.isPresent() == false) goto L17;
            return this.f39385d;
        L17:
            throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
        L19:
            if (((JwtRsaSsaPssParameters) this.f39382a.get()).d().equals(JwtRsaSsaPssParameters.KidStrategy.f39365c) == false) goto L27;
            if (this.f39385d.isPresent() == true) goto L25;
            return Optional.empty();
        L25:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
        L27:
            throw new IllegalStateException("Unknown kid strategy");
        }

        private static RsaSsaPssParameters.HashType c(JwtRsaSsaPssParameters.Algorithm r3) {
            if (r3.equals(JwtRsaSsaPssParameters.Algorithm.f39354b) == false) goto L7;
            return RsaSsaPssParameters.HashType.f41007b;
        L7:
            if (r3.equals(JwtRsaSsaPssParameters.Algorithm.f39355c) == false) goto L11;
            return RsaSsaPssParameters.HashType.f41008c;
        L11:
            if (r3.equals(JwtRsaSsaPssParameters.Algorithm.f39356d) == false) goto L15;
            return RsaSsaPssParameters.HashType.f41009d;
        L15:
            throw new GeneralSecurityException("unknown algorithm " + String.valueOf(r3));
        }

        private static int d(JwtRsaSsaPssParameters.Algorithm r3) {
            if (r3.equals(JwtRsaSsaPssParameters.Algorithm.f39354b) == false) goto L7;
            return 32;
        L7:
            if (r3.equals(JwtRsaSsaPssParameters.Algorithm.f39355c) == false) goto L11;
            return 48;
        L11:
            if (r3.equals(JwtRsaSsaPssParameters.Algorithm.f39356d) == false) goto L15;
            return 64;
        L15:
            throw new GeneralSecurityException("unknown algorithm " + String.valueOf(r3));
        }

        public JwtRsaSsaPssPublicKey a() {
            if (this.f39382a.isPresent() == false) goto L25;
            if (this.f39383b.isPresent() == false) goto L23;
            RsaSsaPssParameters.HashType r3 = c(((JwtRsaSsaPssParameters) this.f39382a.get()).c());
            RsaSsaPssParameters r4 = RsaSsaPssParameters.b().c(((JwtRsaSsaPssParameters) this.f39382a.get()).e()).d(((JwtRsaSsaPssParameters) this.f39382a.get()).f()).f(r3).b(r3).e(d(((JwtRsaSsaPssParameters) this.f39382a.get()).c())).g(RsaSsaPssParameters.Variant.f41014e).a();
            RsaSsaPssPublicKey r5 = RsaSsaPssPublicKey.e().e(r4).d((BigInteger) this.f39383b.get()).a();
            if (((JwtRsaSsaPssParameters) this.f39382a.get()).a() == false) goto L14;
            if (this.f39384c.isPresent() == true) goto L14;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L14:
            if (((JwtRsaSsaPssParameters) this.f39382a.get()).a() == true) goto L21;
            if (this.f39384c.isPresent() == false) goto L21;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L21:
            return new JwtRsaSsaPssPublicKey((JwtRsaSsaPssParameters) this.f39382a.get(), r5, this.f39384c, b(), null);
        L23:
            throw new GeneralSecurityException("Cannot build without modulus");
        L25:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder e(String r3) {
            this.f39385d = Optional.of(r3);
            return this;
        }

        public Builder f(Integer r3) {
            this.f39384c = Optional.of(r3);
            return this;
        }

        public Builder g(BigInteger r3) {
            this.f39383b = Optional.of(r3);
            return this;
        }

        public Builder h(JwtRsaSsaPssParameters r3) {
            this.f39382a = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39382a = Optional.empty();
            this.f39383b = Optional.empty();
            this.f39384c = Optional.empty();
            this.f39385d = Optional.empty();
        }
    }

    /* synthetic */ JwtRsaSsaPssPublicKey(JwtRsaSsaPssParameters r3, RsaSsaPssPublicKey r4, Optional r5, Optional r6, n1 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder d() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.f39380c.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey
    public /* bridge */ /* synthetic */ JwtSignatureParameters c() {
        return g();
    }

    public Optional e() {
        return this.f39381d;
    }

    public BigInteger f() {
        return this.f39379b.g();
    }

    public JwtRsaSsaPssParameters g() {
        return this.f39378a;
    }

    public RsaSsaPssPublicKey h() {
        return this.f39379b;
    }

    private JwtRsaSsaPssPublicKey(JwtRsaSsaPssParameters r3, RsaSsaPssPublicKey r4, Optional r5, Optional r6) {
        this.f39378a = r3;
        this.f39379b = r4;
        this.f39380c = r5;
        this.f39381d = r6;
    }
}
