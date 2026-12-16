package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.AesEaxKey;
import com.google.crypto.tink.subtle.AesEaxJce;

/* JADX INFO: loaded from: classes4.dex */
public final class AesEaxAead {
    public static Aead a(AesEaxKey r3) {
        return AesEaxJce.c(r3);
    }
}
