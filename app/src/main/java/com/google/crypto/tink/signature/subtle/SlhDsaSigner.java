package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.SlhDsaPrivateKey;
import com.google.crypto.tink.signature.internal.SlhDsaSignConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class SlhDsaSigner {
    public static PublicKeySign a(SlhDsaPrivateKey r3) {
        return SlhDsaSignConscrypt.b(r3);
    }
}
