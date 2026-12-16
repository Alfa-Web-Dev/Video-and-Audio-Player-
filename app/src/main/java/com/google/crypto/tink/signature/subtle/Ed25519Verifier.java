package com.google.crypto.tink.signature.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.subtle.Ed25519Verify;

/* JADX INFO: loaded from: classes4.dex */
public final class Ed25519Verifier {
    public static PublicKeyVerify a(Ed25519PublicKey r3) {
        return Ed25519Verify.b(r3);
    }
}
