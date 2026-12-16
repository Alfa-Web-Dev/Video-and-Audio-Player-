package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.streamingaead.internal.WrappedStreamingAead;

/* JADX INFO: loaded from: classes4.dex */
public class StreamingAeadWrapper implements PrimitiveWrapper<StreamingAead, StreamingAead> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final StreamingAeadWrapper f41359a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PrimitiveConstructor f41360b = null;

    static {
        f41359a = new StreamingAeadWrapper();
        f41360b = PrimitiveConstructor.b(new d0(), LegacyProtoKey.class, StreamingAead.class);
    }

    StreamingAeadWrapper() {
    }

    public static void d() {
        MutablePrimitiveRegistry.b().d(f41359a);
        MutablePrimitiveRegistry.b().c(f41360b);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return StreamingAead.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public /* bridge */ /* synthetic */ Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return e(r3, r4);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class c() {
        return StreamingAead.class;
    }

    public StreamingAead e(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return WrappedStreamingAead.a(r3, r4);
    }
}
