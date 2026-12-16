package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public class SlhDsaPrivateKey extends SignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SlhDsaPublicKey f41095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f41096b;

    private SlhDsaPrivateKey(SlhDsaPublicKey r3, SecretBytes r4) {
        this.f41095a = r3;
        this.f41096b = r4;
    }

    public static SlhDsaPrivateKey f(SlhDsaPublicKey r3, SecretBytes r4) {
        if (r4.c() != 64) goto L15;
        if (r3.f().c() != SlhDsaParameters.HashType.f41086b) goto L13;
        if (r3.f().d() != 64) goto L13;
        if (r3.f().e() != SlhDsaParameters.SignatureType.f41090c) goto L13;
        return new SlhDsaPrivateKey(r3, r4);
    L13:
        throw new GeneralSecurityException("Unknown SKH-DSA instance; only SLH-DSA-SHA2-128S is currently supported");
    L15:
        throw new GeneralSecurityException("Incorrect private key size for SLH-DSA");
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

    public SlhDsaParameters g() {
        return this.f41095a.f();
    }

    public SecretBytes h() {
        return this.f41096b;
    }

    public SlhDsaPublicKey i() {
        return this.f41095a;
    }
}
