package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.aead.internal.InsecureNonceAesGcmJce;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
final class AesGcmHpkeAead implements HpkeAead {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38936a;

    AesGcmHpkeAead(int r4) {
        if (r4 != 16) goto L5;
    L9:
        this.f38936a = r4;
        return;
    L5:
        if (r4 == 32) goto L9;
        throw new InvalidAlgorithmParameterException("Unsupported key length: " + r4);
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public byte[] a(byte[] r3, byte[] r4, byte[] r5, int r6, byte[] r7) {
        if (r3.length != this.f38936a) goto L7;
        return new InsecureNonceAesGcmJce(r3).b(r4, r5, r6, r7);
    L7:
        throw new InvalidAlgorithmParameterException("Unexpected key length: " + r3.length);
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public int b() {
        return 12;
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public int c() {
        return this.f38936a;
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public byte[] d() {
        int r3 = this.f38936a;
        if (r3 == 16) goto L11;
        if (r3 != 32) goto L9;
        return HpkeUtil.f38996l;
    L9:
        throw new GeneralSecurityException("Could not determine HPKE AEAD ID");
    L11:
        return HpkeUtil.f38995k;
    }
}
