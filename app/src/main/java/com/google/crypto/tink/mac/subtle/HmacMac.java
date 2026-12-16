package com.google.crypto.tink.mac.subtle;

import com.google.crypto.tink.Mac;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.subtle.PrfMac;

/* JADX INFO: loaded from: classes4.dex */
public final class HmacMac {
    public static Mac a(HmacKey r3) {
        return PrfMac.d(r3);
    }
}
