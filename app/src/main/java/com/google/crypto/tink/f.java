package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.prf.HmacPrfKey;
import com.google.crypto.tink.subtle.PrfHmacJce;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ f() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return PrfHmacJce.d((HmacPrfKey) r3);
    }
}
