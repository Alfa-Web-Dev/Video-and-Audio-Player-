package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.signature.MlDsaPublicKey;
import com.google.crypto.tink.signature.internal.MlDsaVerifyConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class MlDsaVerifier {
    public static PublicKeyVerify a(MlDsaPublicKey r3) {
        return MlDsaVerifyConscrypt.b(r3);
    }
}
