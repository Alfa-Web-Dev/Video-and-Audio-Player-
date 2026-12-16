package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtRsaSsaPkcs1PublicKeyVerify;

/* JADX INFO: loaded from: classes4.dex */
final class JwtRsaSsaPkcs1VerifyKeyManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final PrimitiveConstructor f39348a = null;

    static {
        f39348a = PrimitiveConstructor.b(new k1(), JwtRsaSsaPkcs1PublicKey.class, JwtPublicKeyVerify.class);
    }

    static JwtPublicKeyVerify a(JwtRsaSsaPkcs1PublicKey r3) {
        return JwtRsaSsaPkcs1PublicKeyVerify.a(r3);
    }

    static String b() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPkcs1PublicKey";
    }
}
