package com.google.crypto.tink.jwt;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.jwt.subtle.JwtMlDsaPublicKeyVerify;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ x() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return JwtMlDsaPublicKeyVerify.a((JwtMlDsaPublicKey) r3);
    }
}
