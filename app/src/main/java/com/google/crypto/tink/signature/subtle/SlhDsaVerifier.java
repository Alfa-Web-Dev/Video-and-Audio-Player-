package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.signature.SlhDsaPublicKey;
import com.google.crypto.tink.signature.internal.SlhDsaVerifyConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class SlhDsaVerifier {
    public static PublicKeyVerify a(SlhDsaPublicKey r3) {
        return SlhDsaVerifyConscrypt.b(r3);
    }
}
