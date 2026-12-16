package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtRsaSsaPssPublicKeySign;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ k() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return JwtRsaSsaPssPublicKeySign.a((JwtRsaSsaPssPrivateKey) r3);
    }
}
