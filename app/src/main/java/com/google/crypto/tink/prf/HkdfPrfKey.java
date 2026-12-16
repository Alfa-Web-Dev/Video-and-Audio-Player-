package com.google.crypto.tink.prf;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class HkdfPrfKey extends PrfKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HkdfPrfParameters f39619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f39620b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HkdfPrfParameters f39621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f39622b;

        /* synthetic */ Builder(c r3) {
            this();
        }

        public HkdfPrfKey a() {
            HkdfPrfParameters r3 = this.f39621a;
            if (r3 == null) goto L13;
            if (this.f39622b == null) goto L13;
            if (r3.d() != this.f39622b.c()) goto L11;
            return new HkdfPrfKey(this.f39621a, this.f39622b, null);
        L11:
            throw new GeneralSecurityException("Key size mismatch");
        L13:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }

        public Builder b(SecretBytes r3) {
            this.f39622b = r3;
            return this;
        }

        public Builder c(HkdfPrfParameters r3) {
            this.f39621a = r3;
            return this;
        }

        private Builder() {
            this.f39621a = null;
            this.f39622b = null;
        }
    }

    /* synthetic */ HkdfPrfKey(HkdfPrfParameters r3, SecretBytes r4, c r5) {
        this(r3, r4);
    }

    public static Builder d() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return null;
    }

    @Override // com.google.crypto.tink.prf.PrfKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return f();
    }

    @Override // com.google.crypto.tink.prf.PrfKey
    public /* bridge */ /* synthetic */ PrfParameters c() {
        return f();
    }

    public SecretBytes e() {
        return this.f39620b;
    }

    public HkdfPrfParameters f() {
        return this.f39619a;
    }

    private HkdfPrfKey(HkdfPrfParameters r3, SecretBytes r4) {
        this.f39619a = r3;
        this.f39620b = r4;
    }
}
