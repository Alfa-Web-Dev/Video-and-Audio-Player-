package com.google.crypto.tink.prf.subtle;

import com.google.crypto.tink.prf.HmacPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.subtle.PrfHmacJce;

/* JADX INFO: loaded from: classes4.dex */
public final class HmacPrf {
    public static Prf a(HmacPrfKey r3) {
        return PrfHmacJce.d(r3);
    }
}
