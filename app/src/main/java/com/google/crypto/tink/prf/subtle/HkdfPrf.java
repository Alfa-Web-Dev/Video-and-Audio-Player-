package com.google.crypto.tink.prf.subtle;

import com.google.crypto.tink.prf.HkdfPrfKey;
import com.google.crypto.tink.prf.Prf;
import com.google.crypto.tink.subtle.prf.HkdfStreamingPrf;
import com.google.crypto.tink.subtle.prf.PrfImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class HkdfPrf {
    public static Prf a(HkdfPrfKey r3) {
        return PrfImpl.c(HkdfStreamingPrf.g(r3));
    }
}
