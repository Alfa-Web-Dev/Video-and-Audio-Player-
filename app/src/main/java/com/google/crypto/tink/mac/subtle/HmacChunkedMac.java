package com.google.crypto.tink.mac.subtle;

import com.google.crypto.tink.mac.ChunkedMac;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.internal.ChunkedHmacImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class HmacChunkedMac {
    public static ChunkedMac a(HmacKey r3) {
        return new ChunkedHmacImpl(r3);
    }
}
