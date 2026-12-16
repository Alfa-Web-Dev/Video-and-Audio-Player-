package com.google.crypto.tink.aead.internal;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class InsecureNonceChaCha20Poly1305 extends InsecureNonceChaCha20Poly1305Base {
    public InsecureNonceChaCha20Poly1305(byte[] r3) {
        super(r3);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305Base
    public /* bridge */ /* synthetic */ byte[] a(ByteBuffer r3, byte[] r4, byte[] r5) {
        return super.a(r3, r4, r5);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305Base
    public /* bridge */ /* synthetic */ void b(ByteBuffer r3, byte[] r4, byte[] r5, byte[] r6) {
        super.b(r3, r4, r5, r6);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305Base
    public /* bridge */ /* synthetic */ byte[] c(byte[] r3, byte[] r4, byte[] r5) {
        return super.c(r3, r4, r5);
    }

    @Override // com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305Base
    InsecureNonceChaCha20Base f(byte[] r3, int r4) {
        return new InsecureNonceChaCha20(r3, r4);
    }
}
