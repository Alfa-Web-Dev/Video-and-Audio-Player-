package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.Ed25519Parameters;
import com.google.crypto.tink.signature.Ed25519PrivateKey;
import com.google.crypto.tink.signature.Ed25519PublicKey;
import com.google.crypto.tink.subtle.Ed25519Sign;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class Ed25519KeyCreator {
    public static Ed25519PrivateKey a(Ed25519Parameters r3, Integer r4) {
        if (TinkFipsUtil.c() == true) goto L7;
        Ed25519Sign.KeyPair r5 = Ed25519Sign.KeyPair.c();
        return Ed25519PrivateKey.f(Ed25519PublicKey.e(r3.c(), Bytes.a(r5.b()), r4), SecretBytes.a(r5.a(), InsecureSecretKeyAccess.a()));
    L7:
        throw new GeneralSecurityException("Cannot create a new Ed25519 Key as FIPS mode is enabled.");
    }
}
