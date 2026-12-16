package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class AesGcmSivKey extends AeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesGcmSivParameters f38581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f38582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f38583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f38584d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AesGcmSivParameters f38585a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f38586b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f38587c;

        /* synthetic */ Builder(w0 r3) {
            this();
        }

        private Bytes b() {
            if (this.f38585a.d() != AesGcmSivParameters.Variant.f38598d) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f38585a.d() != AesGcmSivParameters.Variant.f38597c) goto L11;
            return OutputPrefixUtil.a(this.f38587c.intValue());
        L11:
            if (this.f38585a.d() != AesGcmSivParameters.Variant.f38596b) goto L15;
            return OutputPrefixUtil.b(this.f38587c.intValue());
        L15:
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + String.valueOf(this.f38585a.d()));
        }

        public AesGcmSivKey a() {
            AesGcmSivParameters r3 = this.f38585a;
            if (r3 == null) goto L27;
            if (this.f38586b == null) goto L27;
            if (r3.c() != this.f38586b.c()) goto L25;
            if (this.f38585a.a() == false) goto L16;
            if (this.f38587c != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.f38585a.a() == false) goto L18;
        L22:
            Bytes r5 = b();
            return new AesGcmSivKey(this.f38585a, this.f38586b, r5, this.f38587c, null);
        L18:
            if (this.f38587c == null) goto L22;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L25:
            throw new GeneralSecurityException("Key size mismatch");
        L27:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }

        public Builder c(Integer r3) {
            this.f38587c = r3;
            return this;
        }

        public Builder d(SecretBytes r3) {
            this.f38586b = r3;
            return this;
        }

        public Builder e(AesGcmSivParameters r3) {
            this.f38585a = r3;
            return this;
        }

        private Builder() {
            this.f38585a = null;
            this.f38586b = null;
            this.f38587c = null;
        }
    }

    /* synthetic */ AesGcmSivKey(AesGcmSivParameters r3, SecretBytes r4, Bytes r5, Integer r6, w0 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38584d;
    }

    @Override // com.google.crypto.tink.aead.AeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.f38583c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public /* bridge */ /* synthetic */ AeadParameters d() {
        return g();
    }

    public SecretBytes f() {
        return this.f38582b;
    }

    public AesGcmSivParameters g() {
        return this.f38581a;
    }

    private AesGcmSivKey(AesGcmSivParameters r3, SecretBytes r4, Bytes r5, Integer r6) {
        this.f38581a = r3;
        this.f38582b = r4;
        this.f38583c = r5;
        this.f38584d = r6;
    }
}
