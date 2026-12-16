package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.HybridEncrypt;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.hybrid.internal.WrappedHybridEncrypt;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveWrapper;

/* JADX INFO: loaded from: classes4.dex */
public class HybridEncryptWrapper implements PrimitiveWrapper<HybridEncrypt, HybridEncrypt> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HybridEncryptWrapper f38923a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PrimitiveConstructor f38924b = null;

    static {
        f38923a = new HybridEncryptWrapper();
        f38924b = PrimitiveConstructor.b(new i0(), LegacyProtoKey.class, HybridEncrypt.class);
    }

    HybridEncryptWrapper() {
    }

    public static void d() {
        MutablePrimitiveRegistry.b().d(f38923a);
        MutablePrimitiveRegistry.b().c(f38924b);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return HybridEncrypt.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public /* bridge */ /* synthetic */ Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return e(r3, r4);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class c() {
        return HybridEncrypt.class;
    }

    public HybridEncrypt e(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return WrappedHybridEncrypt.a(r3, r4);
    }
}
