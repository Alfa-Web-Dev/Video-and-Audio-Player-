package com.google.crypto.tink.mac.subtle;

import com.google.crypto.tink.Mac;
import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.subtle.PrfMac;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCmacMac {
    public static Mac a(AesCmacKey r3) {
        return PrfMac.c(r3);
    }
}
