package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
class OptionalProvider<T> implements Provider<T>, Deferred<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Deferred.DeferredHandler f41849c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Provider f41850d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Deferred.DeferredHandler f41851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Provider f41852b;

    static {
        f41849c = new k();
        f41850d = new l();
    }

    private OptionalProvider(Deferred.DeferredHandler r3, Provider r4) {
        this.f41851a = r3;
        this.f41852b = r4;
    }

    public static /* synthetic */ Object b() {
        return null;
    }

    public static /* synthetic */ void c(Deferred.DeferredHandler r3, Deferred.DeferredHandler r4, Provider r5) {
        r3.a(r5);
        r4.a(r5);
    }

    public static /* synthetic */ void d(Provider r3) {
    }

    static OptionalProvider e() {
        return new OptionalProvider(f41849c, f41850d);
    }

    static OptionalProvider f(Provider r3) {
        return new OptionalProvider(null, r3);
    }

    @Override // com.google.firebase.inject.Deferred
    public void a(final Deferred.DeferredHandler r4) {
        Provider r3 = this.f41852b;
        Provider r5 = f41850d;
        if (r3 == r5) goto L6;
        r4.a(r3);
        return;
    L6:
        monitor-enter(this);
        Provider r6 = this.f41852b;     // Catch: Throwable -> L15
        if (r6 == r5) goto L10;
        Provider r7 = r6;
    L11:
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r7 == null) goto L20;
        r4.a(r6);
        return;
    L20:
        return;
    L10:
        final Deferred.DeferredHandler r8 = this.f41851a;     // Catch: Throwable -> L15
        this.f41851a = new m(r8, r4);     // Catch: Throwable -> L15
        r7 = null;
    L15:
        th = move-exception;
        throw th;
    }

    void g(Provider r3) {
        if (this.f41852b != f41850d) goto L13;
        monitor-enter(this);
        Deferred.DeferredHandler r4 = this.f41851a;     // Catch: Throwable -> L9
        this.f41851a = null;     // Catch: Throwable -> L9
        this.f41852b = r3;     // Catch: Throwable -> L9
        monitor-exit(this);     // Catch: Throwable -> L9
        r4.a(r3);
        return;
    L9:
        th = move-exception;
        throw th;
    L13:
        throw new IllegalStateException("provide() can be called only once.");
    }

    @Override // com.google.firebase.inject.Provider
    public Object get() {
        return this.f41852b.get();
    }
}
