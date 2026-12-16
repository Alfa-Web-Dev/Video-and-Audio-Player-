package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.signature.MlDsaPrivateKey;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class JwtMlDsaPrivateKey extends JwtSignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JwtMlDsaPublicKey f39287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MlDsaPrivateKey f39288b;

    private JwtMlDsaPrivateKey(JwtMlDsaPublicKey r3, MlDsaPrivateKey r4) {
        this.f39287a = r3;
        this.f39288b = r4;
    }

    public static JwtMlDsaPrivateKey e(JwtMlDsaPublicKey r3, SecretBytes r4) {
        return new JwtMlDsaPrivateKey(r3, MlDsaPrivateKey.f(r3.f(), r4));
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

    public MlDsaPrivateKey f() {
        return this.f39288b;
    }

    public JwtMlDsaParameters g() {
        return this.f39287a.g();
    }

    public SecretBytes h() {
        return this.f39288b.h();
    }

    public JwtMlDsaPublicKey i() {
        return this.f39287a;
    }
}
