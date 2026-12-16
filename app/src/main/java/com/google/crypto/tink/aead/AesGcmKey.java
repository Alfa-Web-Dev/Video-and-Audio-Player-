package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class AesGcmKey extends AeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesGcmParameters f38557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f38558b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f38559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f38560d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AesGcmParameters f38561a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f38562b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f38563c;

        /* synthetic */ Builder(s0 r3) {
            this();
        }

        private Bytes b() {
            if (this.f38561a.f() != AesGcmParameters.Variant.f38579d) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f38561a.f() != AesGcmParameters.Variant.f38578c) goto L11;
            return OutputPrefixUtil.a(this.f38563c.intValue());
        L11:
            if (this.f38561a.f() != AesGcmParameters.Variant.f38577b) goto L15;
            return OutputPrefixUtil.b(this.f38563c.intValue());
        L15:
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + String.valueOf(this.f38561a.f()));
        }

        public AesGcmKey a() {
            AesGcmParameters r3 = this.f38561a;
            if (r3 == null) goto L27;
            if (this.f38562b == null) goto L27;
            if (r3.d() != this.f38562b.c()) goto L25;
            if (this.f38561a.a() == false) goto L16;
            if (this.f38563c != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.f38561a.a() == false) goto L18;
        L22:
            Bytes r5 = b();
            return new AesGcmKey(this.f38561a, this.f38562b, r5, this.f38563c, null);
        L18:
            if (this.f38563c == null) goto L22;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L25:
            throw new GeneralSecurityException("Key size mismatch");
        L27:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }

        public Builder c(Integer r3) {
            this.f38563c = r3;
            return this;
        }

        public Builder d(SecretBytes r3) {
            this.f38562b = r3;
            return this;
        }

        public Builder e(AesGcmParameters r3) {
            this.f38561a = r3;
            return this;
        }

        private Builder() {
            this.f38561a = null;
            this.f38562b = null;
            this.f38563c = null;
        }
    }

    /* synthetic */ AesGcmKey(AesGcmParameters r3, SecretBytes r4, Bytes r5, Integer r6, s0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38560d;
    }

    @Override // com.google.crypto.tink.aead.AeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.f38559c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public /* bridge */ /* synthetic */ AeadParameters d() {
        return g();
    }

    public SecretBytes f() {
        return this.f38558b;
    }

    public AesGcmParameters g() {
        return this.f38557a;
    }

    private AesGcmKey(AesGcmParameters r3, SecretBytes r4, Bytes r5, Integer r6) {
        this.f38557a = r3;
        this.f38558b = r4;
        this.f38559c = r5;
        this.f38560d = r6;
    }
}
