package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.RsaSsaPssPrivateKey;
import com.google.crypto.tink.subtle.RsaSsaPssSignJce;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPssSigner {
    public static PublicKeySign a(RsaSsaPssPrivateKey r3) {
        return RsaSsaPssSignJce.b(r3);
    }
}
