package com.google.crypto.tink.jwt.internal;

import com.google.crypto.tink.LowLevelCryptoCaller;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.JwtMlDsaPublicKey;
import com.google.crypto.tink.jwt.JwtPublicKeyVerify;

/* JADX INFO: loaded from: classes4.dex */
@LowLevelCryptoCaller
class JwtMlDsaVerifyKeyManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final PrimitiveConstructor f39429a = null;

    static {
        f39429a = PrimitiveConstructor.b(new com.google.crypto.tink.jwt.x(), JwtMlDsaPublicKey.class, JwtPublicKeyVerify.class);
    }
}
