package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.jwt.JwtEcdsaPrivateKey;
import com.google.crypto.tink.jwt.JwtPublicKeySign;
import com.google.crypto.tink.subtle.EcdsaSignJce;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtEcdsaPublicKeySign implements JwtPublicKeySign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtEcdsaPrivateKey f39444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeySign f39445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39446c;

    private JwtEcdsaPublicKeySign(JwtEcdsaPrivateKey r3, PublicKeySign r4, String r5) {
        this.f39444a = r3;
        this.f39445b = r4;
        this.f39446c = r5;
    }

    public static JwtPublicKeySign a(JwtEcdsaPrivateKey r3) {
        return new JwtEcdsaPublicKeySign(r3, EcdsaSignJce.b(r3.f()), r3.g().c().b());
    }
}
