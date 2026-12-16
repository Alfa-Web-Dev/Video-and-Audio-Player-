package com.google.crypto.tink.mac;

import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.mac.internal.WrappedChunkedMac;

/* JADX INFO: loaded from: classes4.dex */
public class ChunkedMacWrapper implements PrimitiveWrapper<ChunkedMac, ChunkedMac> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ChunkedMacWrapper f39527a = null;

    static {
        f39527a = new ChunkedMacWrapper();
    }

    ChunkedMacWrapper() {
    }

    static void d() {
        MutablePrimitiveRegistry.b().d(f39527a);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return ChunkedMac.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public /* bridge */ /* synthetic */ Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return e(r3, r4);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class c() {
        return ChunkedMac.class;
    }

    public ChunkedMac e(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return WrappedChunkedMac.a(r3, r4);
    }
}
