package org.chromium.net;

/* JADX INFO: loaded from: classes7.dex */
final class zzac {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f98648c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzad f98649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile zzab f98650b;

    static {
        f98648c = new Object();
    }

    public zzac(zzad r3) {
        this.f98649a = r3;
    }

    public final zzab a() {
        if (this.f98650b != null) goto L16;
        Object r3 = f98648c;
        monitor-enter(r3);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (this.f98650b != null) goto L11;
        b();     // Catch: Throwable -> L9
    L11:
        monitor-exit(r3);     // Catch: Throwable -> L9
    L16:
        return this.f98650b;
    }

    public final void b() {
        this.f98650b = this.f98649a.supply();
    }

    public final boolean c() {
        if (this.f98650b == null) goto L6;
        return true;
    L6:
        return false;
    }
}
