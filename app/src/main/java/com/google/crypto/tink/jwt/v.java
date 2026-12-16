package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtMlDsaPublicKeySign;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ v() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return JwtMlDsaPublicKeySign.a((JwtMlDsaPrivateKey) r3);
    }
}
