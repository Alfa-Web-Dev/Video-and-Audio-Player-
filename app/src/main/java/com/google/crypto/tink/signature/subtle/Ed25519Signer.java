package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.subtle.Ed25519Sign;

/* JADX INFO: loaded from: classes4.dex */
public final class Ed25519Signer {
    public static PublicKeySign a(Ed25519PrivateKey r3) {
        return Ed25519Sign.b(r3);
    }
}
