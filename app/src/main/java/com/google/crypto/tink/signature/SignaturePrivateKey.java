package com.google.crypto.tink.signature;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.PrivateKey;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public abstract class SignaturePrivateKey extends Key implements PrivateKey {
    public SignaturePrivateKey() {
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return e().a();
    }

    @Override // com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return d();
    }

    public final Bytes c() {
        return e().c();
    }

    public SignatureParameters d() {
        return e().d();
    }

    public abstract SignaturePublicKey e();
}
