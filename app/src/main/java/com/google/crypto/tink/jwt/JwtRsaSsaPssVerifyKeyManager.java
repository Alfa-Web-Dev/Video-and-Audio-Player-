package com.google.crypto.tink.jwt;

import com.google.crypto.tink.LowLevelCryptoCaller;
import com.google.crypto.tink.internal.PrimitiveConstructor;

/* JADX INFO: loaded from: classes4.dex */
@LowLevelCryptoCaller
final class JwtRsaSsaPssVerifyKeyManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final PrimitiveConstructor f39391a = null;

    static {
        f39391a = PrimitiveConstructor.b(new m(), JwtRsaSsaPssPublicKey.class, JwtPublicKeyVerify.class);
    }

    static String a() {
        return "type.googleapis.com/google.crypto.tink.JwtRsaSsaPssPublicKey";
    }
}
