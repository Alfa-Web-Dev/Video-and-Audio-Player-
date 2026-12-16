package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCtrHmacAeadKey extends AeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesCtrHmacAeadParameters f38499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f38500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SecretBytes f38501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bytes f38502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f38503e;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AesCtrHmacAeadParameters f38504a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f38505b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SecretBytes f38506c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f38507d;

        /* synthetic */ Builder(k0 r3) {
            this();
        }

        private Bytes b() {
            if (this.f38504a.h() != AesCtrHmacAeadParameters.Variant.f38533d) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f38504a.h() != AesCtrHmacAeadParameters.Variant.f38532c) goto L11;
            return OutputPrefixUtil.a(this.f38507d.intValue());
        L11:
            if (this.f38504a.h() != AesCtrHmacAeadParameters.Variant.f38531b) goto L15;
            return OutputPrefixUtil.b(this.f38507d.intValue());
        L15:
            throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: " + String.valueOf(this.f38504a.h()));
        }

        public AesCtrHmacAeadKey a() {
            AesCtrHmacAeadParameters r3 = this.f38504a;
            if (r3 == null) goto L35;
            if (this.f38505b == null) goto L33;
            if (this.f38506c == null) goto L33;
            if (r3.c() != this.f38505b.c()) goto L31;
            if (this.f38504a.e() != this.f38506c.c()) goto L29;
            if (this.f38504a.a() == false) goto L20;
            if (this.f38507d != null) goto L20;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L20:
            if (this.f38504a.a() == false) goto L22;
        L26:
            Bytes r6 = b();
            return new AesCtrHmacAeadKey(this.f38504a, this.f38505b, this.f38506c, r6, this.f38507d, null);
        L22:
            if (this.f38507d == null) goto L26;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L29:
            throw new GeneralSecurityException("HMAC key size mismatch");
        L31:
            throw new GeneralSecurityException("AES key size mismatch");
        L33:
            throw new GeneralSecurityException("Cannot build without key material");
        L35:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder c(SecretBytes r3) {
            this.f38505b = r3;
            return this;
        }

        public Builder d(SecretBytes r3) {
            this.f38506c = r3;
            return this;
        }

        public Builder e(Integer r3) {
            this.f38507d = r3;
            return this;
        }

        public Builder f(AesCtrHmacAeadParameters r3) {
            this.f38504a = r3;
            return this;
        }

        private Builder() {
            this.f38504a = null;
            this.f38505b = null;
            this.f38506c = null;
            this.f38507d = null;
        }
    }

    /* synthetic */ AesCtrHmacAeadKey(AesCtrHmacAeadParameters r3, SecretBytes r4, SecretBytes r5, Bytes r6, Integer r7, k0 r8) {
        this(r3, r4, r5, r6, r7);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38503e;
    }

    @Override // com.google.crypto.tink.aead.AeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.f38502d;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public /* bridge */ /* synthetic */ AeadParameters d() {
        return h();
    }

    public SecretBytes f() {
        return this.f38500b;
    }

    public SecretBytes g() {
        return this.f38501c;
    }

    public AesCtrHmacAeadParameters h() {
        return this.f38499a;
    }

    private AesCtrHmacAeadKey(AesCtrHmacAeadParameters r3, SecretBytes r4, SecretBytes r5, Bytes r6, Integer r7) {
        this.f38499a = r3;
        this.f38500b = r4;
        this.f38501c = r5;
        this.f38502d = r6;
        this.f38503e = r7;
    }
}
