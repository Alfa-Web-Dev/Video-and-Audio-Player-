package com.google.crypto.tink.daead.subtle;

import com.google.crypto.tink.daead.AesSivKey;
import com.google.crypto.tink.subtle.AesSiv;

/* JADX INFO: loaded from: classes4.dex */
public final class AesSivDeterministicAead {
    public static DeterministicAeads a(AesSivKey r3) {
        return AesSiv.b(r3);
    }
}
