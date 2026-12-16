package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.subtle.Base64;
import com.google.crypto.tink.util.SecretBytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtHmacKey extends JwtMacKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtHmacParameters f39239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f39240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Optional f39241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Optional f39242d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Optional f39243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Optional f39244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Optional f39245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Optional f39246d;

        /* synthetic */ Builder(v0 r3) {
            this();
        }

        private Optional b() {
            if (((JwtHmacParameters) this.f39243a.get()).e().equals(JwtHmacParameters.KidStrategy.f39261b) == false) goto L11;
            byte[] r3 = ByteBuffer.allocate(4).putInt(((Integer) this.f39245c.get()).intValue()).array();
            if (this.f39246d.isPresent() == true) goto L9;
            return Optional.of(Base64.j(r3));
        L9:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy BASE64_ENCODED_KEY_ID");
        L11:
            if (((JwtHmacParameters) this.f39243a.get()).e().equals(JwtHmacParameters.KidStrategy.f39263d) == false) goto L19;
            if (this.f39246d.isPresent() == false) goto L17;
            return this.f39246d;
        L17:
            throw new GeneralSecurityException("customKid needs to be set for KidStrategy CUSTOM");
        L19:
            if (((JwtHmacParameters) this.f39243a.get()).e().equals(JwtHmacParameters.KidStrategy.f39262c) == false) goto L27;
            if (this.f39246d.isPresent() == true) goto L25;
            return Optional.empty();
        L25:
            throw new GeneralSecurityException("customKid must not be set for KidStrategy IGNORED");
        L27:
            throw new IllegalStateException("Unknown kid strategy");
        }

        public JwtHmacKey a() {
            if (this.f39243a.isPresent() == false) goto L29;
            if (this.f39244b.isPresent() == false) goto L27;
            if (((JwtHmacParameters) this.f39243a.get()).d() != ((SecretBytes) this.f39244b.get()).c()) goto L25;
            if (((JwtHmacParameters) this.f39243a.get()).a() == false) goto L16;
            if (this.f39245c.isPresent() == true) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (((JwtHmacParameters) this.f39243a.get()).a() == true) goto L23;
            if (this.f39245c.isPresent() == false) goto L23;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            return new JwtHmacKey((JwtHmacParameters) this.f39243a.get(), (SecretBytes) this.f39244b.get(), this.f39245c, b(), null);
        L25:
            throw new GeneralSecurityException("Key size mismatch");
        L27:
            throw new GeneralSecurityException("KeyBytes are required");
        L29:
            throw new GeneralSecurityException("Parameters are required");
        }

        public Builder c(String r3) {
            this.f39246d = Optional.of(r3);
            return this;
        }

        public Builder d(int r3) {
            this.f39245c = Optional.of(Integer.valueOf(r3));
            return this;
        }

        public Builder e(SecretBytes r3) {
            this.f39244b = Optional.of(r3);
            return this;
        }

        public Builder f(JwtHmacParameters r3) {
            this.f39243a = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39243a = Optional.empty();
            this.f39244b = Optional.empty();
            this.f39245c = Optional.empty();
            this.f39246d = Optional.empty();
        }
    }

    /* synthetic */ JwtHmacKey(JwtHmacParameters r3, SecretBytes r4, Optional r5, Optional r6, v0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder d() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return (Integer) this.f39241c.orElse(null);
    }

    @Override // com.google.crypto.tink.jwt.JwtMacKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.jwt.JwtMacKey
    public /* bridge */ /* synthetic */ JwtMacParameters c() {
        return g();
    }

    public SecretBytes e() {
        return this.f39240b;
    }

    public Optional f() {
        return this.f39242d;
    }

    public JwtHmacParameters g() {
        return this.f39239a;
    }

    private JwtHmacKey(JwtHmacParameters r3, SecretBytes r4, Optional r5, Optional r6) {
        this.f39239a = r3;
        this.f39240b = r4;
        this.f39241c = r5;
        this.f39242d = r6;
    }
}
