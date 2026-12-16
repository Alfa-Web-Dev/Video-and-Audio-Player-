package com.google.crypto.tink.jwt.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.jwt.JwtEcdsaParameters;
import com.google.crypto.tink.jwt.JwtEcdsaPrivateKey;
import com.google.crypto.tink.jwt.JwtEcdsaPublicKey;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.SecretBigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtEcdsaKeyCreator {
    public static JwtEcdsaPrivateKey a(JwtEcdsaParameters r3, Integer r4) {
        if (TinkFipsUtil.c() == true) goto L5;
    L9:
        KeyPair r5 = EllipticCurves.j(r3.c().a());
        ECPublicKey r6 = (ECPublicKey) r5.getPublic();
        ECPrivateKey r7 = (ECPrivateKey) r5.getPrivate();
        JwtEcdsaPublicKey.Builder r8 = JwtEcdsaPublicKey.d().g(r3).h(r6.getW());
        if (r4 == null) goto L13;
        r8.f(r4);
    L13:
        return JwtEcdsaPrivateKey.e(r8.a(), SecretBigInteger.a(r7.getS(), InsecureSecretKeyAccess.a()));
    L5:
        if (TinkFipsUtil.b() == true) goto L9;
        throw new GeneralSecurityException("Cannot create JwtEcdsaPrivateKey in FIPS mode without FIPS module");
    }
}
