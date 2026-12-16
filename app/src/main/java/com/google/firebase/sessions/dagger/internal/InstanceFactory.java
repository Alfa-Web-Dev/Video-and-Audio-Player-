package com.google.firebase.sessions.dagger.internal;

import com.google.firebase.sessions.dagger.Lazy;

/* JADX INFO: loaded from: classes4.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InstanceFactory f44972b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f44973a;

    static {
        f44972b = new InstanceFactory(null);
    }

    private InstanceFactory(Object r3) {
        this.f44973a = r3;
    }

    public static Factory a(Object r3) {
        return new InstanceFactory(Preconditions.c(r3, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.f44973a;
    }
}
