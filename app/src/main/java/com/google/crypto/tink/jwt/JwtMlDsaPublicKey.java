package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.MlDsaParameters;
import com.google.crypto.tink.signature.MlDsaPublicKey;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class JwtMlDsaPublicKey extends JwtSignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtMlDsaParameters f39289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MlDsaPublicKey f39290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional f39291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional f39292d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional f39293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional f39294b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional f39295c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional f39296d;

        /* synthetic */ Builder(e1 r3) {
            this();
        }

        private Optional b() {
            if (((JwtMlDsaParameters) this.f39293a.get()).d().equals(JwtMlDsaParameters.KidStrategy.f39283b) == false) goto L11;
            if (this.f39296d.isPresent() == true) goto L9;
            return Optional.of(Base64.j(ByteBuffer.allocate(4).putInt(((Integer) this.f39295c.get()).intValue()).array()));
        L9:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
        L11:
            if (((JwtMlDsaParameters) this.f39293a.get()).d().equals(JwtMlDsaParameters.KidStrategy.f39285d) == false) goto L19;
            if (this.f39296d.isPresent() == false) goto L17;
            return this.f39296d;
        L17:
            throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
        L19:
            if (((JwtMlDsaParameters) this.f39293a.get()).d().equals(JwtMlDsaParameters.KidStrategy.f39284c) == false) goto L27;
            if (this.f39296d.isPresent() == true) goto L25;
            return Optional.empty();
        L25:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
        L27:
            throw new IllegalStateException("Unknown kid strategy");
        }

        private static MlDsaParameters.MlDsaInstance c(JwtMlDsaParameters r3) {
            if (r3.c().equals(JwtMlDsaParameters.Algorithm.f39279b) == false) goto L7;
            return MlDsaParameters.MlDsaInstance.f40904b;
        L7:
            if (r3.c().equals(JwtMlDsaParameters.Algorithm.f39280c) == false) goto L11;
            return MlDsaParameters.MlDsaInstance.f40905c;
        L11:
            if (r3.c().equals(JwtMlDsaParameters.Algorithm.f39281d) == false) goto L15;
            return MlDsaParameters.MlDsaInstance.f40906d;
        L15:
            throw new GeneralSecurityException("unknown algorithm in parameters: " + String.valueOf(r3));
        }

        public JwtMlDsaPublicKey a() {
            if (this.f39293a.isPresent() == false) goto L25;
            if (this.f39294b.isPresent() == false) goto L23;
            if (((JwtMlDsaParameters) this.f39293a.get()).a() == false) goto L14;
            if (this.f39295c.isPresent() == true) goto L14;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L14:
            if (((JwtMlDsaParameters) this.f39293a.get()).a() == false) goto L16;
        L20:
            MlDsaParameters r3 = MlDsaParameters.b(c((JwtMlDsaParameters) this.f39293a.get()), MlDsaParameters.Variant.f40909c);
            MlDsaPublicKey r4 = MlDsaPublicKey.e().d(r3).e((Bytes) this.f39294b.get()).a();
            return new JwtMlDsaPublicKey((JwtMlDsaParameters) this.f39293a.get(), r4, b(), this.f39295c, null);
        L16:
            if (this.f39295c.isPresent() == false) goto L20;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            throw new GeneralSecurityException("Cannot build without public key bytes");
        L25:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder d(String r3) {
            this.f39296d = Optional.of(r3);
            return this;
        }

        public Builder e(Integer r3) {
            this.f39295c = Optional.of(r3);
            return this;
        }

        public Builder f(JwtMlDsaParameters r3) {
            this.f39293a = Optional.of(r3);
            return this;
        }

        public Builder g(Bytes r3) {
            this.f39294b = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39293a = Optional.empty();
            this.f39294b = Optional.empty();
            this.f39295c = Optional.empty();
            this.f39296d = Optional.empty();
        }
    }

    /* synthetic */ JwtMlDsaPublicKey(JwtMlDsaParameters r3, MlDsaPublicKey r4, Optional r5, Optional r6, e1 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder d() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.f39292d.orElse(null);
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
        return this.f39291c;
    }

    public MlDsaPublicKey f() {
        return this.f39290b;
    }

    public JwtMlDsaParameters g() {
        return this.f39289a;
    }

    private JwtMlDsaPublicKey(JwtMlDsaParameters r3, MlDsaPublicKey r4, Optional r5, Optional r6) {
        this.f39289a = r3;
        this.f39290b = r4;
        this.f39291c = r5;
        this.f39292d = r6;
    }
}
