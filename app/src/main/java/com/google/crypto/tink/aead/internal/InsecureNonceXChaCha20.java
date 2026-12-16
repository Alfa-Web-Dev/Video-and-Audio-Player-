package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class InsecureNonceXChaCha20 extends InsecureNonceChaCha20Base {
    public InsecureNonceXChaCha20(byte[] r3, int r4) {
        super(r3, r4);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Base
    int[] b(int[] r4, int r5) {
        if (r4.length != (e() / 4)) goto L7;
        int[] r3 = new int[16];
        ChaCha20Util.e(r3, ChaCha20Util.b(this.f38738a, r4));
        r3[12] = r5;
        r3[13] = 0;
        r3[14] = r4[4];
        r3[15] = r4[5];
        return r3;
    L7:
        throw new IllegalArgumentException(String.format("XChaCha20 uses 192-bit nonces, but got a %d-bit nonce", new Object[]{Integer.valueOf(r4.length * 32)}));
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
    int e() {
        return 24;
    }
}
