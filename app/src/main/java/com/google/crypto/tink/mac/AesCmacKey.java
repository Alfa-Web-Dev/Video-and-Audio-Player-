package com.google.crypto.tink.mac;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class AesCmacKey extends MacKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesCmacParameters f39505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f39506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f39507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f39508d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AesCmacParameters f39509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f39510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f39511c;

        /* synthetic */ Builder(a r3) {
            this();
        }

        private Bytes b() {
            if (this.f39509a.f() != AesCmacParameters.Variant.f39525e) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f39509a.f() == AesCmacParameters.Variant.f39524d) goto L18;
            if (this.f39509a.f() == AesCmacParameters.Variant.f39523c) goto L18;
            if (this.f39509a.f() != AesCmacParameters.Variant.f39522b) goto L16;
            return OutputPrefixUtil.b(this.f39511c.intValue());
        L16:
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + String.valueOf(this.f39509a.f()));
        L18:
            return OutputPrefixUtil.a(this.f39511c.intValue());
        }

        public AesCmacKey a() {
            AesCmacParameters r3 = this.f39509a;
            if (r3 == null) goto L27;
            if (this.f39510b == null) goto L27;
            if (r3.d() != this.f39510b.c()) goto L25;
            if (this.f39509a.a() == false) goto L16;
            if (this.f39511c != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.f39509a.a() == false) goto L18;
        L22:
            Bytes r5 = b();
            return new AesCmacKey(this.f39509a, this.f39510b, r5, this.f39511c, null);
        L18:
            if (this.f39511c == null) goto L22;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L25:
            throw new GeneralSecurityException("Key size mismatch");
        L27:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }

        public Builder c(SecretBytes r3) {
            this.f39510b = r3;
            return this;
        }

        public Builder d(Integer r3) {
            this.f39511c = r3;
            return this;
        }

        public Builder e(AesCmacParameters r3) {
            this.f39509a = r3;
            return this;
        }

        private Builder() {
            this.f39509a = null;
            this.f39510b = null;
            this.f39511c = null;
        }
    }

    /* synthetic */ AesCmacKey(AesCmacParameters r3, SecretBytes r4, Bytes r5, Integer r6, a r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f39508d;
    }

    @Override // com.google.crypto.tink.mac.MacKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.mac.MacKey
    public Bytes c() {
        return this.f39507c;
    }

    @Override // com.google.crypto.tink.mac.MacKey
    public /* bridge */ /* synthetic */ MacParameters d() {
        return g();
    }

    public SecretBytes f() {
        return this.f39506b;
    }

    public AesCmacParameters g() {
        return this.f39505a;
    }

    private AesCmacKey(AesCmacParameters r3, SecretBytes r4, Bytes r5, Integer r6) {
        this.f39505a = r3;
        this.f39506b = r4;
        this.f39507c = r5;
        this.f39508d = r6;
    }
}
