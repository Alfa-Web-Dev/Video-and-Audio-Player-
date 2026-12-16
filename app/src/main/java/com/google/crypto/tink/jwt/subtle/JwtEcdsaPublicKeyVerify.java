package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.jwt.JwtEcdsaPublicKey;
import com.google.crypto.tink.jwt.JwtPublicKeyVerify;
import com.google.crypto.tink.subtle.EcdsaVerifyJce;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtEcdsaPublicKeyVerify implements JwtPublicKeyVerify {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtEcdsaPublicKey f39447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeyVerify f39448b;

    private JwtEcdsaPublicKeyVerify(JwtEcdsaPublicKey r3, PublicKeyVerify r4) {
        this.f39447a = r3;
        this.f39448b = r4;
    }

    public static JwtPublicKeyVerify a(JwtEcdsaPublicKey r3) {
        return new JwtEcdsaPublicKeyVerify(r3, EcdsaVerifyJce.b(r3.e()));
    }
}
