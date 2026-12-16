package com.google.crypto.tink.internal;

import com.google.crypto.tink.Key;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PrimitiveConstructor<KeyT extends Key, PrimitiveT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f39160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f39161b;

    public interface PrimitiveConstructionFunction<KeyT extends Key, PrimitiveT> {
        Object a(Key r3);
    }

    /* synthetic */ PrimitiveConstructor(Class r3, Class r4, r r5) {
        this(r3, r4);
    }

    public static PrimitiveConstructor b(final PrimitiveConstructionFunction r3, final Class r4, final Class r5) {
        return new AnonymousClass1(r4, r5, r3);
    }

    public abstract Object a(Key r3);

    public Class c() {
        return this.f39160a;
    }

    public Class d() {
        return this.f39161b;
    }

    private PrimitiveConstructor(Class r3, Class r4) {
        this.f39160a = r3;
        this.f39161b = r4;
    }
}
