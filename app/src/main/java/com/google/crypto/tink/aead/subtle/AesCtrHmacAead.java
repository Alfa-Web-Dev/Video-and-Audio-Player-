package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.AesCtrHmacAeadKey;
import com.google.crypto.tink.subtle.EncryptThenAuthenticate;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCtrHmacAead {
    public static Aead a(AesCtrHmacAeadKey r3) {
        return EncryptThenAuthenticate.c(r3);
    }
}
