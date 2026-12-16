package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.subtle.EcdsaSignJce;

/* JADX INFO: loaded from: classes4.dex */
public final class EcdsaSigner {
    public static PublicKeySign a(EcdsaPrivateKey r3) {
        return EcdsaSignJce.b(r3);
    }
}
