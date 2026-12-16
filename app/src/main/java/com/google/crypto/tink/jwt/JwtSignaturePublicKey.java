package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JwtSignaturePublicKey extends Key {
    public JwtSignaturePublicKey() {
    }

    @Override // com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return c();
    }

    public abstract JwtSignatureParameters c();
}
