package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public class MlDsaPrivateKey extends SignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MlDsaPublicKey f40911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f40912b;

    private MlDsaPrivateKey(MlDsaPublicKey r3, SecretBytes r4) {
        this.f40911a = r3;
        this.f40912b = r4;
    }

    public static MlDsaPrivateKey f(MlDsaPublicKey r3, SecretBytes r4) {
        if (r4.c() != 32) goto L16;
        if (r3.f().c() == MlDsaParameters.MlDsaInstance.f40904b) goto L14;
        if (r3.f().c() == MlDsaParameters.MlDsaInstance.f40905c) goto L14;
        if (r3.f().c() == MlDsaParameters.MlDsaInstance.f40906d) goto L14;
        throw new GeneralSecurityException("Unknown ML-DSA instance: " + String.valueOf(r3.f().c()) + ", only ML-DSA-{44,65,87} are supported");
    L14:
        return new MlDsaPrivateKey(r3, r4);
    L16:
        throw new GeneralSecurityException("Incorrect private seed size for ML-DSA");
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return g();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignaturePublicKey e() {
        return i();
    }

    public MlDsaParameters g() {
        return this.f40911a.f();
    }

    public SecretBytes h() {
        return this.f40912b;
    }

    public MlDsaPublicKey i() {
        return this.f40911a;
    }
}
