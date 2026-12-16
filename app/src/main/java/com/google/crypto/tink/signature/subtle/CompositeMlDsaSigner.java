package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.CompositeMlDsaPrivateKey;
import com.google.crypto.tink.signature.internal.CompositeMlDsaSignConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class CompositeMlDsaSigner {
    public static PublicKeySign a(CompositeMlDsaPrivateKey r3) {
        return CompositeMlDsaSignConscrypt.b(r3);
    }
}
