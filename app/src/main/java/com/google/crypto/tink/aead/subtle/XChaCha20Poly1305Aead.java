package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.XChaCha20Poly1305Key;
import com.google.crypto.tink.aead.internal.XChaCha20Poly1305Jce;
import com.google.crypto.tink.subtle.XChaCha20Poly1305;

/* JADX INFO: loaded from: classes4.dex */
public final class XChaCha20Poly1305Aead {
    public static Aead a(XChaCha20Poly1305Key r3) {
        if (XChaCha20Poly1305Jce.e() == false) goto L7;
        return XChaCha20Poly1305Jce.c(r3);
    L7:
        return XChaCha20Poly1305.c(r3);
    }
}
