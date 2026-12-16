package com.google.crypto.tink.jwt.internal;

import com.google.crypto.tink.LowLevelCryptoCaller;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.JwtMlDsaPrivateKey;
import com.google.crypto.tink.jwt.JwtPublicKeySign;
import com.google.crypto.tink.jwt.e0;

/* JADX INFO: loaded from: classes4.dex */
@LowLevelCryptoCaller
public final class JwtMlDsaSignKeyManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PrimitiveConstructor f39426a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final KeyCreator f39427b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f39428c = null;

    static {
        f39426a = PrimitiveConstructor.b(new com.google.crypto.tink.jwt.v(), JwtMlDsaPrivateKey.class, JwtPublicKeySign.class);
        f39427b = new e0();
        f39428c = TinkFipsUtil.AlgorithmFipsCompatibility.f38783a;
    }
}
