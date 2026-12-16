package com.google.crypto.tink.aead.subtle;

import com.google.crypto.tink.Aead;
import com.google.crypto.tink.aead.XAesGcmKey;
import com.google.crypto.tink.aead.internal.XAesGcm;

/* JADX INFO: loaded from: classes4.dex */
public final class XAesGcmAead {
    public static Aead a(XAesGcmKey r3) {
        return XAesGcm.c(r3);
    }
}
