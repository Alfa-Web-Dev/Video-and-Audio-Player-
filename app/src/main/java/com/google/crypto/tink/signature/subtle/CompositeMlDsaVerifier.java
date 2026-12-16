package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.signature.CompositeMlDsaPublicKey;
import com.google.crypto.tink.signature.internal.CompositeMlDsaVerifyConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class CompositeMlDsaVerifier {
    public static PublicKeyVerify a(CompositeMlDsaPublicKey r3) {
        return CompositeMlDsaVerifyConscrypt.b(r3);
    }
}
