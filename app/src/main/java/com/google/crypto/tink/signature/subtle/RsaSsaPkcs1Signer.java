package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.RsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.signature.internal.RsaSsaPkcs1SignJce;

/* JADX INFO: loaded from: classes4.dex */
public final class RsaSsaPkcs1Signer {
    public static PublicKeySign a(RsaSsaPkcs1PrivateKey r3) {
        return RsaSsaPkcs1SignJce.b(r3);
    }
}
