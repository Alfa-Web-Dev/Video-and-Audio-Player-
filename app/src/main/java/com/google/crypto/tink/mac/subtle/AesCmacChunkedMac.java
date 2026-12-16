package com.google.crypto.tink.mac.subtle;

import com.google.crypto.tink.mac.AesCmacKey;
import com.google.crypto.tink.mac.ChunkedMac;
import com.google.crypto.tink.mac.internal.ChunkedAesCmacImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCmacChunkedMac {
    public static ChunkedMac a(AesCmacKey r3) {
        return ChunkedAesCmacImpl.a(r3);
    }
}
