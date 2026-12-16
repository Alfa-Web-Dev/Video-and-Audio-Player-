package com.google.crypto.tink.signature;

import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.PublicKeySign;
import com.google.crypto.tink.internal.LegacyProtoKey;
import com.google.crypto.tink.internal.MutablePrimitiveRegistry;
import com.google.crypto.tink.internal.PrimitiveConstructor;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.signature.internal.WrappedPublicKeySign;

/* JADX INFO: loaded from: classes4.dex */
public class PublicKeySignWrapper implements PrimitiveWrapper<PublicKeySign, PublicKeySign> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PublicKeySignWrapper f40941a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final PrimitiveConstructor f40942b = null;

    static {
        f40941a = new PublicKeySignWrapper();
        f40942b = PrimitiveConstructor.b(new g0(), LegacyProtoKey.class, PublicKeySign.class);
    }

    PublicKeySignWrapper() {
    }

    public static void d() {
        MutablePrimitiveRegistry.b().d(f40941a);
        MutablePrimitiveRegistry.b().c(f40942b);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class a() {
        return PublicKeySign.class;
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public /* bridge */ /* synthetic */ Object b(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return e(r3, r4);
    }

    @Override // com.google.crypto.tink.internal.PrimitiveWrapper
    public Class c() {
        return PublicKeySign.class;
    }

    public PublicKeySign e(KeysetHandleInterface r3, PrimitiveWrapper.PrimitiveFactory r4) {
        return WrappedPublicKeySign.a(r3, r4);
    }
}
