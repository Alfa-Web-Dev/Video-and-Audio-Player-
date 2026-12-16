package com.google.crypto.tink.daead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class AesSivKey extends DeterministicAeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesSivParameters f38786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f38787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f38788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f38789d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private AesSivParameters f38790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f38791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f38792c;

        /* synthetic */ Builder(a r3) {
            this();
        }

        private Bytes b() {
            if (this.f38790a.d() != AesSivParameters.Variant.f38803d) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f38790a.d() != AesSivParameters.Variant.f38802c) goto L11;
            return OutputPrefixUtil.a(this.f38792c.intValue());
        L11:
            if (this.f38790a.d() != AesSivParameters.Variant.f38801b) goto L15;
            return OutputPrefixUtil.b(this.f38792c.intValue());
        L15:
            throw new IllegalStateException("Unknown AesSivParameters.Variant: " + String.valueOf(this.f38790a.d()));
        }

        public AesSivKey a() {
            AesSivParameters r3 = this.f38790a;
            if (r3 == null) goto L27;
            if (this.f38791b == null) goto L27;
            if (r3.c() != this.f38791b.c()) goto L25;
            if (this.f38790a.a() == false) goto L16;
            if (this.f38792c != null) goto L16;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L16:
            if (this.f38790a.a() == false) goto L18;
        L22:
            Bytes r5 = b();
            return new AesSivKey(this.f38790a, this.f38791b, r5, this.f38792c, null);
        L18:
            if (this.f38792c == null) goto L22;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L25:
            throw new GeneralSecurityException("Key size mismatch");
        L27:
            throw new IllegalArgumentException("Cannot build without parameters and/or key material");
        }

        public Builder c(Integer r3) {
            this.f38792c = r3;
            return this;
        }

        public Builder d(SecretBytes r3) {
            this.f38791b = r3;
            return this;
        }

        public Builder e(AesSivParameters r3) {
            this.f38790a = r3;
            return this;
        }

        private Builder() {
            this.f38790a = null;
            this.f38791b = null;
            this.f38792c = null;
        }
    }

    /* synthetic */ AesSivKey(AesSivParameters r3, SecretBytes r4, Bytes r5, Integer r6, a r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38789d;
    }

    @Override // com.google.crypto.tink.daead.DeterministicAeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.daead.DeterministicAeadKey
    public Bytes c() {
        return this.f38788c;
    }

    @Override // com.google.crypto.tink.daead.DeterministicAeadKey
    public /* bridge */ /* synthetic */ DeterministicAeadParameters d() {
        return g();
    }

    public SecretBytes f() {
        return this.f38787b;
    }

    public AesSivParameters g() {
        return this.f38786a;
    }

    private AesSivKey(AesSivParameters r3, SecretBytes r4, Bytes r5, Integer r6) {
        this.f38786a = r3;
        this.f38787b = r4;
        this.f38788c = r5;
        this.f38789d = r6;
    }
}
