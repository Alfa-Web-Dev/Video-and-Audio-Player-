package com.google.crypto.tink.jwt.subtle;

import com.google.crypto.tink.PublicKeyVerify;
import com.google.crypto.tink.jwt.JwtPublicKeyVerify;
import com.google.crypto.tink.jwt.JwtRsaSsaPssPublicKey;
import com.google.crypto.tink.subtle.RsaSsaPssVerifyJce;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPssPublicKeyVerify implements JwtPublicKeyVerify {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtRsaSsaPssPublicKey f39466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PublicKeyVerify f39467b;

    private JwtRsaSsaPssPublicKeyVerify(JwtRsaSsaPssPublicKey r3, PublicKeyVerify r4) {
        this.f39466a = r3;
        this.f39467b = r4;
    }

    public static JwtPublicKeyVerify a(JwtRsaSsaPssPublicKey r3) {
        return new JwtRsaSsaPssPublicKeyVerify(r3, RsaSsaPssVerifyJce.b(r3.h()));
    }
}
