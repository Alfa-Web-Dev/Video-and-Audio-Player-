package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public class Lazy<T> implements Provider<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f41844c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f41845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Provider f41846b;

    static {
        f41844c = new Object();
    }

    public Lazy(Provider r3) {
        this.f41845a = f41844c;
        this.f41846b = r3;
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        Object r3 = this.f41845a;
        Object r4 = f41844c;
        if (r3 != r4) goto L14;
        monitor-enter(this);
        Object r5 = this.f41845a;     // Catch: Throwable -> L8
        if (r5 != r4) goto L10;
        r5 = this.f41846b.get();     // Catch: Throwable -> L8
        this.f41845a = r5;     // Catch: Throwable -> L8
        this.f41846b = null;     // Catch: Throwable -> L8
    L10:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r5;
    L8:
        th = move-exception;
        throw th;
    L14:
        return r3;
    }
}
