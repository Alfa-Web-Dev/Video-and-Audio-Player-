package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.signature.EcdsaPrivateKey;
import com.google.crypto.tink.subtle.EcdsaSignJce;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ k() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return EcdsaSignJce.b((EcdsaPrivateKey) r3);
    }
}
