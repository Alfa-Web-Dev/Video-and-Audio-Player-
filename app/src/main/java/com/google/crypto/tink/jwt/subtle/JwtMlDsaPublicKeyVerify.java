package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.jwt.JwtMlDsaPublicKey;
import com.google.crypto.tink.jwt.JwtPublicKeyVerify;
import com.google.crypto.tink.signature.internal.MlDsaVerifyConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtMlDsaPublicKeyVerify implements JwtPublicKeyVerify {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtMlDsaPublicKey f39456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeyVerify f39457b;

    private JwtMlDsaPublicKeyVerify(JwtMlDsaPublicKey r3, PublicKeyVerify r4) {
        this.f39456a = r3;
        this.f39457b = r4;
    }

    public static JwtPublicKeyVerify a(JwtMlDsaPublicKey r3) {
        return new JwtMlDsaPublicKeyVerify(r3, MlDsaVerifyConscrypt.b(r3.f()));
    }
}
