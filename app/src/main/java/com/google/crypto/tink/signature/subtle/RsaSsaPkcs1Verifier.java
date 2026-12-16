package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.signature.RsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPkcs1Verifier {
    public static PublicKeyVerify a(RsaSsaPkcs1PublicKey r3) {
        return RsaSsaPkcs1VerifyJce.b(r3);
    }
}
