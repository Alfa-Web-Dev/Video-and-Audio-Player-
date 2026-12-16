package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.Ed25519;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class Ed25519PrivateKey extends SignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ed25519PublicKey f40890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f40891b;

    private Ed25519PrivateKey(Ed25519PublicKey r3, SecretBytes r4) {
        this.f40890a = r3;
        this.f40891b = r4;
    }

    public static Ed25519PrivateKey f(Ed25519PublicKey r3, SecretBytes r4) {
        if (r3 == null) goto L14;
        if (r4.c() != 32) goto L12;
        if (Arrays.equals(r3.h().d(), Ed25519.v(Ed25519.j(r4.d(InsecureSecretKeyAccess.a())))) == false) goto L10;
        return new Ed25519PrivateKey(r3, r4);
    L10:
        throw new GeneralSecurityException("Ed25519 keys mismatch");
    L12:
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + r4.c());
    L14:
        throw new GeneralSecurityException("Ed25519 key cannot be constructed without an Ed25519 public key");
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

    public Ed25519Parameters g() {
        return this.f40890a.g();
    }

    public SecretBytes h() {
        return this.f40891b;
    }

    public Ed25519PublicKey i() {
        return this.f40890a;
    }
}
