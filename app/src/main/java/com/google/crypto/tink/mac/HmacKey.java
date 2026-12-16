package com.google.crypto.tink.mac;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class HmacKey extends MacKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HmacParameters f39528a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f39529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f39530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f39531d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HmacParameters f39532a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f39533b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f39534c;

        /* synthetic */ Builder(f r3) {
            this();
        }

        private Bytes b() {
            if (this.f39532a.g() != HmacParameters.Variant.f39558e) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f39532a.g() == HmacParameters.Variant.f39557d) goto L18;
            if (this.f39532a.g() == HmacParameters.Variant.f39556c) goto L18;
            if (this.f39532a.g() != HmacParameters.Variant.f39555b) goto L16;
            return OutputPrefixUtil.b(this.f39534c.intValue());
        L16:
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + String.valueOf(this.f39532a.g()));
        L18:
            return OutputPrefixUtil.a(this.f39534c.intValue());
        }

        public HmacKey a() {
            HmacParameters r3 = this.f39532a;
            if (r3 == null) goto L27;
            if (this.f39533b == null) goto L27;
            if (r3.e() != this.f39533b.c()) goto L25;
            if (this.f39532a.a() == false) goto L16;
            if (this.f39534c != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.f39532a.a() == false) goto L18;
        L22:
            Bytes r5 = b();
            return new HmacKey(this.f39532a, this.f39533b, r5, this.f39534c, null);
        L18:
            if (this.f39534c == null) goto L22;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L25:
            throw new GeneralSecurityException("Key size mismatch");
        L27:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }

        public Builder c(Integer r3) {
            this.f39534c = r3;
            return this;
        }

        public Builder d(SecretBytes r3) {
            this.f39533b = r3;
            return this;
        }

        public Builder e(HmacParameters r3) {
            this.f39532a = r3;
            return this;
        }

        private Builder() {
            this.f39532a = null;
            this.f39533b = null;
            this.f39534c = null;
        }
    }

    /* synthetic */ HmacKey(HmacParameters r3, SecretBytes r4, Bytes r5, Integer r6, f r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f39531d;
    }

    @Override // com.google.crypto.tink.mac.MacKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.mac.MacKey
    public Bytes c() {
        return this.f39530c;
    }

    @Override // com.google.crypto.tink.mac.MacKey
    public /* bridge */ /* synthetic */ MacParameters d() {
        return g();
    }

    public SecretBytes f() {
        return this.f39529b;
    }

    public HmacParameters g() {
        return this.f39528a;
    }

    private HmacKey(HmacParameters r3, SecretBytes r4, Bytes r5, Integer r6) {
        this.f39528a = r3;
        this.f39529b = r4;
        this.f39530c = r5;
        this.f39531d = r6;
    }
}
