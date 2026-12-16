package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.MlDsaPrivateKey;
import com.google.crypto.tink.signature.internal.MlDsaSignConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class MlDsaSigner {
    public static PublicKeySign a(MlDsaPrivateKey r3) {
        return MlDsaSignConscrypt.b(r3);
    }
}
