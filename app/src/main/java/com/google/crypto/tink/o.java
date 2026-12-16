package com.google.crypto.tink;

import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder;
import com.google.crypto.tink.mac.internal.WrappedChunkedMac;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o implements ProtoBasedConfigurationBuilder.WrapFunction {
    public /* synthetic */ o() {
    }

    @Override // com.google.crypto.tink.internal.ProtoBasedConfigurationBuilder.WrapFunction
    public final Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return WrappedChunkedMac.a(r3, r4);
    }
}
