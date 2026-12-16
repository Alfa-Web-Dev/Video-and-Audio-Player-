package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtEcdsaPublicKeyVerify;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ l() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return JwtEcdsaPublicKeyVerify.a((JwtEcdsaPublicKey) r3);
    }
}
