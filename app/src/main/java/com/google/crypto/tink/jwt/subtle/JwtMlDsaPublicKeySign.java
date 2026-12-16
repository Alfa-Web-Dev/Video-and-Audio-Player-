package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.jwt.JwtMlDsaPrivateKey;
import com.google.crypto.tink.jwt.JwtPublicKeySign;
import com.google.crypto.tink.signature.internal.MlDsaSignConscrypt;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtMlDsaPublicKeySign implements JwtPublicKeySign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtMlDsaPrivateKey f39453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeySign f39454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39455c;

    private JwtMlDsaPublicKeySign(JwtMlDsaPrivateKey r3, PublicKeySign r4, String r5) {
        this.f39453a = r3;
        this.f39454b = r4;
        this.f39455c = r5;
    }

    public static JwtPublicKeySign a(JwtMlDsaPrivateKey r3) {
        return new JwtMlDsaPublicKeySign(r3, MlDsaSignConscrypt.b(r3.f()), r3.g().c().a());
    }
}
