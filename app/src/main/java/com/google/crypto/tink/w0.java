package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.subtle.PrfMac;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w0 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ w0() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return PrfMac.d((HmacKey) r3);
    }
}
