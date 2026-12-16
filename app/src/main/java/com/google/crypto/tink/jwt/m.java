package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtRsaSsaPssPublicKeyVerify;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ m() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return JwtRsaSsaPssPublicKeyVerify.a((JwtRsaSsaPssPublicKey) r3);
    }
}
