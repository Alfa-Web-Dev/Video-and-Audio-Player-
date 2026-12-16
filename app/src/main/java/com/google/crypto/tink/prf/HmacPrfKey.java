package com.google.crypto.tink.prf;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class HmacPrfKey extends PrfKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HmacPrfParameters f39639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f39640b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private HmacPrfParameters f39641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBytes f39642b;

        /* synthetic */ Builder(h r3) {
            this();
        }

        public HmacPrfKey a() {
            HmacPrfParameters r3 = this.f39641a;
            if (r3 == null) goto L13;
            if (this.f39642b == null) goto L13;
            if (r3.d() != this.f39642b.c()) goto L11;
            return new HmacPrfKey(this.f39641a, this.f39642b, null);
        L11:
            throw new GeneralSecurityException("Key size mismatch");
        L13:
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }

        public Builder b(SecretBytes r3) {
            this.f39642b = r3;
            return this;
        }

        public Builder c(HmacPrfParameters r3) {
            this.f39641a = r3;
            return this;
        }

        private Builder() {
            this.f39641a = null;
            this.f39642b = null;
        }
    }

    /* synthetic */ HmacPrfKey(HmacPrfParameters r3, SecretBytes r4, h r5) {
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
        return this.f39640b;
    }

    public HmacPrfParameters f() {
        return this.f39639a;
    }

    private HmacPrfKey(HmacPrfParameters r3, SecretBytes r4) {
        this.f39639a = r3;
        this.f39640b = r4;
    }
}
