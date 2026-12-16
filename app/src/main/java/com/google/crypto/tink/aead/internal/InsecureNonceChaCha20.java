package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class InsecureNonceChaCha20 extends InsecureNonceChaCha20Base {
    public InsecureNonceChaCha20(byte[] r3, int r4) {
        super(r3, r4);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Base
    public int[] b(int[] r4, int r5) {
        if (r4.length != (e() / 4)) goto L7;
        int[] r3 = new int[16];
        ChaCha20Util.e(r3, this.f38738a);
        r3[12] = r5;
        System.arraycopy(r4, 0, r3, 13, r4.length);
        return r3;
    L7:
        throw new IllegalArgumentException(String.format("ChaCha20 uses 96-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(r4.length * 32)}));
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Base
    public /* bridge */ /* synthetic */ byte[] c(byte[] r3, ByteBuffer r4) {
        return super.c(r3, r4);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Base
    public /* bridge */ /* synthetic */ void d(ByteBuffer r3, byte[] r4, byte[] r5) {
        super.d(r3, r4, r5);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Base
    public int e() {
        return 12;
    }
}
