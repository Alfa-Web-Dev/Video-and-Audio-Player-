package com.google.crypto.tink.signature.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.signature.EcdsaParameters;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.subtle.EllipticCurves;
import com.google.crypto.tink.util.SecretBigInteger;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: loaded from: classes4.dex */
public final class EcdsaKeyCreator {
    public static EcdsaPrivateKey a(EcdsaParameters r3, Integer r4) {
        if (TinkFipsUtil.c() == true) goto L5;
    L9:
        KeyPair r5 = EllipticCurves.j(r3.c().a());
        ECPublicKey r6 = (ECPublicKey) r5.getPublic();
        ECPrivateKey r7 = (ECPrivateKey) r5.getPrivate();
        EcdsaPublicKey r8 = EcdsaPublicKey.e().d(r3).c(r4).e(r6.getW()).a();
        return EcdsaPrivateKey.f().c(r8).b(SecretBigInteger.a(r7.getS(), InsecureSecretKeyAccess.a())).a();
    L5:
        if (TinkFipsUtil.b() == true) goto L9;
        throw new GeneralSecurityException("Cannot create EcdsaPrivateKey in FIPS mode without FIPS module");
    }
}
