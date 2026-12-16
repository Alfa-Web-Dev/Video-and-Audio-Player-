package com.google.crypto.tink.prf;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class AesCmacPrfKey extends PrfKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesCmacPrfParameters f39613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f39614b;

    private AesCmacPrfKey(AesCmacPrfParameters r3, SecretBytes r4) {
        this.f39613a = r3;
        this.f39614b = r4;
    }

    public static AesCmacPrfKey d(AesCmacPrfParameters r3, SecretBytes r4) {
        if (r3.c() != r4.c()) goto L7;
        return new AesCmacPrfKey(r3, r4);
    L7:
        throw new GeneralSecurityException("Key size mismatch");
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
        return this.f39614b;
    }

    public AesCmacPrfParameters f() {
        return this.f39613a;
    }
}
