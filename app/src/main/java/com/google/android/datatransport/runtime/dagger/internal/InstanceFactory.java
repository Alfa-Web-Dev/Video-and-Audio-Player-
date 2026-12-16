package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;

/* JADX INFO: loaded from: classes3.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InstanceFactory f33159b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f33160a;

    static {
        f33159b = new InstanceFactory(null);
    }

    private InstanceFactory(Object r3) {
        this.f33160a = r3;
    }

    public static Factory a(Object r3) {
        return new InstanceFactory(Preconditions.c(r3, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f33160a;
    }
}
