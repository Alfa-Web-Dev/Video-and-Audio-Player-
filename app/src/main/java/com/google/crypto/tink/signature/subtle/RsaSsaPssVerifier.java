package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.signature.RsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.RsaSsaPssVerifyJce;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPssVerifier {
    public static PublicKeyVerify a(RsaSsaPssPublicKey r3) {
        return RsaSsaPssVerifyJce.b(r3);
    }
}
