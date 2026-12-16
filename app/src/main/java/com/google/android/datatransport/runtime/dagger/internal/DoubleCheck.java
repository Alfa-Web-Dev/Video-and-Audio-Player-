package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DoubleCheck<T> implements Provider<T>, Lazy<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f33156c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Provider f33157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f33158b;

    static {
        f33156c = new Object();
    }

    private DoubleCheck(Provider r3) {
        this.f33158b = f33156c;
        this.f33157a = r3;
    }

    public static Provider a(Provider r3) {
        Preconditions.b(r3);
        if ((r3 instanceof DoubleCheck) == false) goto L6;
        return r3;
    L6:
        return new DoubleCheck(r3);
    }

    private static Object b(Object r3, Object r4) {
        if (r3 == f33156c) goto L8;
        if (r3 != r4) goto L7;
        return r4;
    L7:
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r3 + " & " + r4 + ". This is likely due to a circular dependency.");
    L8:
        return r4;
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object r3 = this.f33158b;
        Object r4 = f33156c;
        if (r3 != r4) goto L14;
        monitor-enter(this);
        Object r5 = this.f33158b;     // Catch: Throwable -> L8
        if (r5 != r4) goto L10;
        r5 = this.f33157a.get();     // Catch: Throwable -> L8
        this.f33158b = b(this.f33158b, r5);     // Catch: Throwable -> L8
        this.f33157a = null;     // Catch: Throwable -> L8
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
