package com.google.crypto.tink;

import com.google.crypto.tink.aead.AesCtrHmacAeadKey;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.subtle.EncryptThenAuthenticate;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class p0 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ p0() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return EncryptThenAuthenticate.c((AesCtrHmacAeadKey) r3);
    }
}
