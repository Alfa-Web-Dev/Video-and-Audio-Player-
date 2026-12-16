package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.AesGcmKey;
import com.google.crypto.tink.subtle.AesGcmJce;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcmAead {
    public static Aead a(AesGcmKey r3) {
        return AesGcmJce.c(r3);
    }
}
