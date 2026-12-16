package com.google.android.play.core.appupdate.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class zzad implements zzaf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f34200c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile zzaf f34201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f34202b;

    static {
        f34200c = new Object();
    }

    private zzad(zzaf r3) {
        this.f34202b = f34200c;
        this.f34201a = r3;
    }

    public static zzaf a(zzaf r3) {
        r3.getClass();
        if ((r3 instanceof zzad) == false) goto L6;
        return r3;
    L6:
        return new zzad(r3);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzaf
    public final Object zza() {
        Object r3 = this.f34202b;
        Object r4 = f34200c;
        if (r3 != r4) goto L20;
        monitor-enter(this);
        Object r5 = this.f34202b;     // Catch: Throwable -> L13
        if (r5 != r4) goto L16;
        r5 = this.f34201a.zza();     // Catch: Throwable -> L13
        Object r6 = this.f34202b;     // Catch: Throwable -> L13
        if (r6 == r4) goto L15;
        if (r6 == r5) goto L15;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r6 + " & " + r5 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L13
    L15:
        this.f34202b = r5;     // Catch: Throwable -> L13
        this.f34201a = null;     // Catch: Throwable -> L13
    L16:
        monitor-exit(this);     // Catch: Throwable -> L13
        return r5;
    L13:
        th = move-exception;
        throw th;
    L20:
        return r3;
    }
}
