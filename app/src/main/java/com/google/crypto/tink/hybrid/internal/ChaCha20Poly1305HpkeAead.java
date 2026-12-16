package com.google.crypto.tink.hybrid.internal;

import com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305;
import com.google.crypto.tink.aead.internal.InsecureNonceChaCha20Poly1305Jce;
import com.google.errorprone.annotations.Immutable;
import java.security.InvalidAlgorithmParameterException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
final class ChaCha20Poly1305HpkeAead implements HpkeAead {
    ChaCha20Poly1305HpkeAead() {
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public byte[] a(byte[] r3, byte[] r4, byte[] r5, int r6, byte[] r7) {
        if (r3.length != c()) goto L15;
        if (InsecureNonceChaCha20Poly1305Jce.c() == true) goto L7;
        byte[] r8 = new InsecureNonceChaCha20Poly1305(r3).c(r4, r5, r7);
        if (r8.length > (Integer.MAX_VALUE - r6)) goto L13;
        byte[] r9 = new byte[r8.length + r6];
        System.arraycopy(r8, 0, r9, r6, r8.length);
        return r9;
    L13:
        throw new InvalidAlgorithmParameterException("Plaintext too long");
    L7:
        return InsecureNonceChaCha20Poly1305Jce.a(r3).b(r4, r5, r6, r7);
    L15:
        throw new InvalidAlgorithmParameterException("Unexpected key length: " + c());
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public int b() {
        return 12;
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public int c() {
        return 32;
    }

    @Override // com.google.crypto.tink.hybrid.internal.HpkeAead
    public byte[] d() {
        return HpkeUtil.f38997m;
    }
}
