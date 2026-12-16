package com.google.crypto.tink;

import com.google.crypto.tink.aead.AesGcmKey;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.subtle.AesGcmJce;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ w() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return AesGcmJce.c((AesGcmKey) r3);
    }
}
