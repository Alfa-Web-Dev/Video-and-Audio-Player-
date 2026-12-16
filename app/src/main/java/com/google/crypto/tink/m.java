package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.signature.EcdsaPublicKey;
import com.google.crypto.tink.subtle.EcdsaVerifyJce;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ m() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return EcdsaVerifyJce.b((EcdsaPublicKey) r3);
    }
}
