package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.mac.HmacKey;
import com.google.crypto.tink.mac.internal.ChunkedHmacImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x0 implements PrimitiveConstructor.PrimitiveConstructionFunction {
    public /* synthetic */ x0() {
    }

    @Override // com.google.crypto.tink.internal.PrimitiveConstructor.PrimitiveConstructionFunction
    public final Object a(Key r3) {
        return new ChunkedHmacImpl((HmacKey) r3);
    }
}
