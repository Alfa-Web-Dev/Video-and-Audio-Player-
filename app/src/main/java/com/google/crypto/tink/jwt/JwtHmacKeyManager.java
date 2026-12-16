package com.google.crypto.tink.jwt;

import com.google.crypto.tink.KeyManager;
import com.google.crypto.tink.LowLevelCryptoCaller;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.KeyCreator;
import com.google.crypto.tink.internal.LegacyKeyManagerImpl;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtHmac;
import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@LowLevelCryptoCaller
public final class JwtHmacKeyManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final KeyManager f39247a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PrimitiveConstructor f39248b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final KeyCreator f39249c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final TinkFipsUtil.AlgorithmFipsCompatibility f39250d = null;

    static {
        f39247a = LegacyKeyManagerImpl.e("type.googleapis.com/google.crypto.tink.JwtHmacKey", Void.class, KeyData.KeyMaterialType.f39902c, com.google.crypto.tink.proto.JwtHmacKey.f0());
        f39248b = PrimitiveConstructor.b(new w0(), JwtHmacKey.class, JwtMac.class);
        f39249c = new x0();
        f39250d = TinkFipsUtil.AlgorithmFipsCompatibility.f38784b;
    }

    public static /* synthetic */ JwtMac a(JwtHmacKey r3) {
        return c(r3);
    }

    public static /* synthetic */ JwtHmacKey b(JwtHmacParameters r3, Integer r4) {
        return d(r3, r4);
    }

    private static JwtMac c(JwtHmacKey r3) {
        return JwtHmac.a(r3);
    }

    private static JwtHmacKey d(JwtHmacParameters r3, Integer r4) {
        f(r3);
        JwtHmacKey.Builder r5 = JwtHmacKey.d().f(r3).e(SecretBytes.b(r3.d()));
        if (r3.a() == false) goto L9;
        if (r4 == null) goto L7;
        r5.d(r4.intValue());
        goto L9
    L7:
        throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
    L9:
        return r5.a();
    }

    static String e() {
        return "type.googleapis.com/google.crypto.tink.JwtHmacKey";
    }

    private static void f(JwtHmacParameters r3) {
        if (r3.c().equals(JwtHmacParameters.Algorithm.f39254b) == false) goto L5;
        int r4 = 32;
    L7:
        if (r3.c().equals(JwtHmacParameters.Algorithm.f39255c) == false) goto L10;
        r4 = 48;
    L10:
        if (r3.c().equals(JwtHmacParameters.Algorithm.f39256d) == false) goto L13;
        r4 = 64;
    L13:
        if (r3.d() < r4) goto L16;
        return;
    L16:
        throw new GeneralSecurityException("Key size must be at least " + r4);
    L5:
        r4 = Integer.MAX_VALUE;
        goto L7
    }
}
