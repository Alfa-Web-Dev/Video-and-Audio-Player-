package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.jwt.JwtPublicKeyVerify;
import com.google.crypto.tink.jwt.JwtRsaSsaPkcs1PublicKey;
import com.google.crypto.tink.subtle.RsaSsaPkcs1VerifyJce;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPkcs1PublicKeyVerify implements JwtPublicKeyVerify {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPkcs1PublicKey f39461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeyVerify f39462b;

    private JwtRsaSsaPkcs1PublicKeyVerify(JwtRsaSsaPkcs1PublicKey r3, PublicKeyVerify r4) {
        this.f39461a = r3;
        this.f39462b = r4;
    }

    public static JwtPublicKeyVerify a(JwtRsaSsaPkcs1PublicKey r3) {
        return new JwtRsaSsaPkcs1PublicKeyVerify(r3, RsaSsaPkcs1VerifyJce.b(r3.j()));
    }
}
