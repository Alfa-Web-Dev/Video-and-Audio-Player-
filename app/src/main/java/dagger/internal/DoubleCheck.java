package dagger.internal;

import dagger.Lazy;

/* JADX INFO: loaded from: classes6.dex */
public final class DoubleCheck<T> implements Provider<T>, Lazy<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f81601c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Provider f81602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f81603b;

    static {
        f81601c = new Object();
    }

    private DoubleCheck(Provider r3) {
        this.f81603b = f81601c;
        this.f81602a = r3;
    }

    private synchronized Object a() {
        monitor-enter(this);
        Object r3 = this.f81603b;     // Catch: Throwable -> L7
        if (r3 != f81601c) goto L9;
        r3 = this.f81602a.get();     // Catch: Throwable -> L7
        this.f81603b = d(this.f81603b, r3);     // Catch: Throwable -> L7
        this.f81602a = null;     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static Lazy b(Provider r3) {
        if ((r3 instanceof Lazy) == false) goto L7;
        return (Lazy) r3;
    L7:
        return new DoubleCheck((Provider) Preconditions.b(r3));
    }

    public static Provider c(Provider r3) {
        Preconditions.b(r3);
        if ((r3 instanceof DoubleCheck) == false) goto L6;
        return r3;
    L6:
        return new DoubleCheck(r3);
    }

    private static Object d(Object r3, Object r4) {
        if (r3 == f81601c) goto L8;
        if (r3 != r4) goto L7;
        return r4;
    L7:
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r3 + " & " + r4 + ". This is likely due to a circular dependency.");
    L8:
        return r4;
    }

    @Override // javax.inject.Provider
    public Object get() {
        Object r3 = this.f81603b;
        if (r3 == f81601c) goto L5;
        return r3;
    L5:
        return a();
    }
}
