package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKey;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public abstract class JwtSignaturePrivateKey extends Key implements PrivateKey {
    public JwtSignaturePrivateKey() {
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return d().a();
    }

    @Override // com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return c();
    }

    public abstract JwtSignatureParameters c();

    public abstract JwtSignaturePublicKey d();
}
