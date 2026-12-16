package com.google.crypto.tink.hybrid.subtle;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.hybrid.EciesPublicKey;
import com.google.crypto.tink.subtle.EciesAeadHkdfHybridEncrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class EciesEncrypt {
    public static HybridEncrypt a(EciesPublicKey r3) {
        return EciesAeadHkdfHybridEncrypt.b(r3);
    }
}
