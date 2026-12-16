package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.jwt.JwtPublicKeySign;
import com.google.crypto.tink.jwt.JwtRsaSsaPssPrivateKey;
import com.google.crypto.tink.subtle.RsaSsaPssSignJce;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPssPublicKeySign implements JwtPublicKeySign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPssPrivateKey f39463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeySign f39464b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39465c;

    private JwtRsaSsaPssPublicKeySign(JwtRsaSsaPssPrivateKey r3, PublicKeySign r4, String r5) {
        this.f39463a = r3;
        this.f39464b = r4;
        this.f39465c = r5;
    }

    public static JwtPublicKeySign a(JwtRsaSsaPssPrivateKey r3) {
        return new JwtRsaSsaPssPublicKeySign(r3, RsaSsaPssSignJce.b(r3.n()), r3.g().c().a());
    }
}
