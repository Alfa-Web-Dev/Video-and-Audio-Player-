package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.subtle.EcdsaVerifyJce;

/* JADX INFO: loaded from: classes4.dex */
public final class EcdsaVerifier {
    public static PublicKeyVerify a(EcdsaPublicKey r3) {
        return EcdsaVerifyJce.b(r3);
    }
}
