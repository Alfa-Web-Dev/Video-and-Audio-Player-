package com.google.crypto.tink.jwt.internal;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.config.internal.TinkFipsUtil;
import com.google.crypto.tink.internal.ConscryptUtil;
import com.google.crypto.tink.jwt.JwtMlDsaParameters;
import com.google.crypto.tink.jwt.JwtMlDsaPrivateKey;
import com.google.crypto.tink.jwt.JwtMlDsaPublicKey;
import com.google.crypto.tink.signature.internal.MlDsaVerifyConscrypt;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtMlDsaKeyCreator {
    public static JwtMlDsaPrivateKey a(JwtMlDsaParameters r5, Integer r6) {
        if (TinkFipsUtil.c() == true) goto L25;
        Provider r3 = ConscryptUtil.a();
        if (r3 == null) goto L23;
        if (r5.c() != JwtMlDsaParameters.Algorithm.f39279b) goto L10;
        KeyPairGenerator r4 = KeyPairGenerator.getInstance("ML-DSA-44", r3);
        KeyFactory r7 = KeyFactory.getInstance("ML-DSA-44", r3);
    L15:
        KeyPair r8 = r4.generateKeyPair();
        JwtMlDsaPublicKey.Builder r9 = JwtMlDsaPublicKey.d().g(Bytes.a(((MlDsaVerifyConscrypt.RawKeySpec) r7.getKeySpec(r8.getPublic(), MlDsaVerifyConscrypt.RawKeySpec.class)).getEncoded())).f(r5);
        if (r6 == null) goto L19;
        r9.e(r6);
    L19:
        return JwtMlDsaPrivateKey.e(r9.a(), SecretBytes.a(((MlDsaVerifyConscrypt.RawKeySpec) r7.getKeySpec(r8.getPrivate(), MlDsaVerifyConscrypt.RawKeySpec.class)).getEncoded(), InsecureSecretKeyAccess.a()));
    L10:
        if (r5.c() != JwtMlDsaParameters.Algorithm.f39280c) goto L13;
        r4 = KeyPairGenerator.getInstance("ML-DSA-65", r3);
        r7 = KeyFactory.getInstance("ML-DSA-65", r3);
        goto L15
    L13:
        if (r5.c() != JwtMlDsaParameters.Algorithm.f39281d) goto L21;
        r4 = KeyPairGenerator.getInstance("ML-DSA-87", r3);
        r7 = KeyFactory.getInstance("ML-DSA-87", r3);
        goto L15
    L21:
        throw new GeneralSecurityException("Unknown JWT ML-DSA algorithm: " + String.valueOf(r5.c()));
    L23:
        throw new GeneralSecurityException("Obtaining Conscrypt provider failed");
    L25:
        throw new GeneralSecurityException("Cannot create new JwtMlDsaPrivateKeys in FIPS mode");
    }
}
