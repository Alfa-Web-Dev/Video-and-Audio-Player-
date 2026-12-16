package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class JwtEcdsaPrivateKey extends JwtSignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JwtEcdsaPublicKey f39222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final EcdsaPrivateKey f39223b;

    private JwtEcdsaPrivateKey(JwtEcdsaPublicKey r3, EcdsaPrivateKey r4) {
        this.f39222a = r3;
        this.f39223b = r4;
    }

    public static JwtEcdsaPrivateKey e(JwtEcdsaPublicKey r3, SecretBigInteger r4) {
        return new JwtEcdsaPrivateKey(r3, EcdsaPrivateKey.f().c(r3.e()).b(r4).a());
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    public /* bridge */ /* synthetic */ JwtSignatureParameters c() {
        return g();
    }

    @Override // com.google.crypto.tink.jwt.JwtSignaturePrivateKey
    public /* bridge */ /* synthetic */ JwtSignaturePublicKey d() {
        return i();
    }

    public EcdsaPrivateKey f() {
        return this.f39223b;
    }

    public JwtEcdsaParameters g() {
        return this.f39222a.g();
    }

    public SecretBigInteger h() {
        return this.f39223b.h();
    }

    public JwtEcdsaPublicKey i() {
        return this.f39222a;
    }
}
