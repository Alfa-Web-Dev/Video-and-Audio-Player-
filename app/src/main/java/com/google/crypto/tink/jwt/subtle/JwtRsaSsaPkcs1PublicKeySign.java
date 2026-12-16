package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.jwt.JwtPublicKeySign;
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PrivateKey;
import com.google.crypto.tink.subtle.RsaSsaPkcs1SignJce;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPkcs1PublicKeySign implements JwtPublicKeySign {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPkcs1PrivateKey f39458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeySign f39459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39460c;

    private JwtRsaSsaPkcs1PublicKeySign(JwtRsaSsaPkcs1PrivateKey r3, PublicKeySign r4, String r5) {
        this.f39458a = r3;
        this.f39459b = r4;
        this.f39460c = r5;
    }

    public static JwtPublicKeySign a(JwtRsaSsaPkcs1PrivateKey r3) {
        return new JwtRsaSsaPkcs1PublicKeySign(r3, RsaSsaPkcs1SignJce.b(r3.n()), r3.g().c().a());
    }
}
