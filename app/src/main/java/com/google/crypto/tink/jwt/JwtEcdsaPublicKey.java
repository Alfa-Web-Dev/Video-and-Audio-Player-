package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.subtle.Base64;
import com.google.errorprone.annotations.Immutable;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class JwtEcdsaPublicKey extends JwtSignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtEcdsaParameters f39224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EcdsaPublicKey f39225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional f39226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional f39227d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional f39228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional f39229b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional f39230c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional f39231d;

        /* synthetic */ Builder(u0 r3) {
            this();
        }

        private Optional b() {
            if (((JwtEcdsaParameters) this.f39228a.get()).d().equals(JwtEcdsaParameters.KidStrategy.f39218b) == false) goto L11;
            if (this.f39231d.isPresent() == true) goto L9;
            return Optional.of(Base64.j(ByteBuffer.allocate(4).putInt(((Integer) this.f39230c.get()).intValue()).array()));
        L9:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
        L11:
            if (((JwtEcdsaParameters) this.f39228a.get()).d().equals(JwtEcdsaParameters.KidStrategy.f39220d) == false) goto L19;
            if (this.f39231d.isPresent() == false) goto L17;
            return this.f39231d;
        L17:
            throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
        L19:
            if (((JwtEcdsaParameters) this.f39228a.get()).d().equals(JwtEcdsaParameters.KidStrategy.f39219c) == false) goto L27;
            if (this.f39231d.isPresent() == true) goto L25;
            return Optional.empty();
        L25:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
        L27:
            throw new IllegalStateException("Unknown kid strategy");
        }

        private static EcdsaParameters.CurveType c(JwtEcdsaParameters r3) {
            if (r3.c().equals(JwtEcdsaParameters.Algorithm.f39211c) == false) goto L7;
            return EcdsaParameters.CurveType.f40850c;
        L7:
            if (r3.c().equals(JwtEcdsaParameters.Algorithm.f39212d) == false) goto L11;
            return EcdsaParameters.CurveType.f40851d;
        L11:
            if (r3.c().equals(JwtEcdsaParameters.Algorithm.f39213e) == false) goto L15;
            return EcdsaParameters.CurveType.f40852e;
        L15:
            throw new GeneralSecurityException("unknown algorithm in parameters: " + String.valueOf(r3));
        }

        private static EcdsaParameters.HashType d(JwtEcdsaParameters r3) {
            if (r3.c().equals(JwtEcdsaParameters.Algorithm.f39211c) == false) goto L7;
            return EcdsaParameters.HashType.f40855b;
        L7:
            if (r3.c().equals(JwtEcdsaParameters.Algorithm.f39212d) == false) goto L11;
            return EcdsaParameters.HashType.f40856c;
        L11:
            if (r3.c().equals(JwtEcdsaParameters.Algorithm.f39213e) == false) goto L15;
            return EcdsaParameters.HashType.f40857d;
        L15:
            throw new GeneralSecurityException("unknown algorithm in parameters: " + String.valueOf(r3));
        }

        public JwtEcdsaPublicKey a() {
            if (this.f39228a.isPresent() == false) goto L25;
            if (this.f39229b.isPresent() == false) goto L23;
            if (((JwtEcdsaParameters) this.f39228a.get()).a() == false) goto L14;
            if (this.f39230c.isPresent() == true) goto L14;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L14:
            if (((JwtEcdsaParameters) this.f39228a.get()).a() == false) goto L16;
        L20:
            EcdsaParameters r3 = EcdsaParameters.b().d(EcdsaParameters.SignatureEncoding.f40859b).b(c((JwtEcdsaParameters) this.f39228a.get())).c(d((JwtEcdsaParameters) this.f39228a.get())).a();
            EcdsaPublicKey r4 = EcdsaPublicKey.e().d(r3).e((ECPoint) this.f39229b.get()).a();
            return new JwtEcdsaPublicKey((JwtEcdsaParameters) this.f39228a.get(), r4, b(), this.f39230c, null);
        L16:
            if (this.f39230c.isPresent() == false) goto L20;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            throw new GeneralSecurityException("Cannot build without public point");
        L25:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder e(String r3) {
            this.f39231d = Optional.of(r3);
            return this;
        }

        public Builder f(Integer r3) {
            this.f39230c = Optional.of(r3);
            return this;
        }

        public Builder g(JwtEcdsaParameters r3) {
            this.f39228a = Optional.of(r3);
            return this;
        }

        public Builder h(ECPoint r3) {
            this.f39229b = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39228a = Optional.empty();
            this.f39229b = Optional.empty();
            this.f39230c = Optional.empty();
            this.f39231d = Optional.empty();
        }
    }

    /* synthetic */ JwtEcdsaPublicKey(JwtEcdsaParameters r3, EcdsaPublicKey r4, Optional r5, Optional r6, u0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder d() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.f39227d.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePublicKey
    public /* bridge */ /* synthetic */ JwtSignatureParameters c() {
        return g();
    }

    public EcdsaPublicKey e() {
        return this.f39225b;
    }

    public Optional f() {
        return this.f39226c;
    }

    public JwtEcdsaParameters g() {
        return this.f39224a;
    }

    public ECPoint h() {
        return this.f39225b.g();
    }

    private JwtEcdsaPublicKey(JwtEcdsaParameters r3, EcdsaPublicKey r4, Optional r5, Optional r6) {
        this.f39224a = r3;
        this.f39225b = r4;
        this.f39226c = r5;
        this.f39227d = r6;
    }
}
