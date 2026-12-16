package com.google.firebase.functions.dagger.internal;

import com.google.firebase.functions.dagger.Lazy;

/* JADX INFO: loaded from: classes4.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InstanceFactory f43958b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43959a;

    static {
        f43958b = new InstanceFactory(null);
    }

    private InstanceFactory(Object r3) {
        this.f43959a = r3;
    }

    public static Factory a(Object r3) {
        return new InstanceFactory(Preconditions.c(r3, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f43959a;
    }
}
