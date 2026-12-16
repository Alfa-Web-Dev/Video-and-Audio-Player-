package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.ChaCha20Poly1305Key;
import com.google.crypto.tink.aead.internal.ChaCha20Poly1305Jce;
import com.google.crypto.tink.subtle.ChaCha20Poly1305;

/* JADX INFO: loaded from: classes4.dex */
public final class ChaCha20Poly1305Aead {
    public static Aead a(ChaCha20Poly1305Key r3) {
        if (ChaCha20Poly1305Jce.f() == false) goto L7;
        return ChaCha20Poly1305Jce.c(r3);
    L7:
        return ChaCha20Poly1305.c(r3);
    }
}
