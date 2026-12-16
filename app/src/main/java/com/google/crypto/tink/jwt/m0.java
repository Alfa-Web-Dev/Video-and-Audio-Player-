package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtEcdsaPublicKeySign;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m0 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ m0() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return JwtEcdsaPublicKeySign.a((JwtEcdsaPrivateKey) r3);
    }
}
