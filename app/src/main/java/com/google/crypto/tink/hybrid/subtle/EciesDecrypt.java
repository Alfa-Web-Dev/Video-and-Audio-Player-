package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.HybridDecrypt;
import com.google.crypto.tink.hybrid.EciesPrivateKey;
import com.google.crypto.tink.subtle.EciesAeadHkdfHybridDecrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class EciesDecrypt {
    public static HybridDecrypt a(EciesPrivateKey r3) {
        return EciesAeadHkdfHybridDecrypt.a(r3);
    }
}
