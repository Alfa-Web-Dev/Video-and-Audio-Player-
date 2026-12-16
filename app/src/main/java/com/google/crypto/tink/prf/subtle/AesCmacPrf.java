package com.google.crypto.tink.prf.subtle;

import com.google.crypto.tink.prf.AesCmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.subtle.PrfAesCmac;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCmacPrf {
    public static Prf a(AesCmacPrfKey r3) {
        return PrfAesCmac.b(r3);
    }
}
