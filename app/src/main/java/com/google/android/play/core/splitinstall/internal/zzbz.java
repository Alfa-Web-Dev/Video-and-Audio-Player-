package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbz implements zzcb, zzby {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f34726c = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile zzcb f34727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f34728b;

    static {
        f34726c = new Object();
    }

    private zzbz(zzcb r3) {
        this.f34728b = f34726c;
        this.f34727a = r3;
    }

    public static zzby a(zzcb r3) {
        if ((r3 instanceof zzby) == false) goto L7;
        return (zzby) r3;
    L7:
        return new zzbz(r3);
    }

    public static zzcb b(zzcb r3) {
        r3.getClass();
        if ((r3 instanceof zzbz) == false) goto L6;
        return r3;
    L6:
        return new zzbz(r3);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzcb, com.google.android.play.core.splitinstall.internal.zzby
    public final Object zza() {
        Object r3 = this.f34728b;
        Object r4 = f34726c;
        if (r3 != r4) goto L20;
        monitor-enter(this);
        Object r5 = this.f34728b;     // Catch: Throwable -> L13
        if (r5 != r4) goto L16;
        r5 = this.f34727a.zza();     // Catch: Throwable -> L13
        Object r6 = this.f34728b;     // Catch: Throwable -> L13
        if (r6 == r4) goto L15;
        if (r6 == r5) goto L15;
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + r6 + " & " + r5 + ". This is likely due to a circular dependency.");     // Catch: Throwable -> L13
    L15:
        this.f34728b = r5;     // Catch: Throwable -> L13
        this.f34727a = null;     // Catch: Throwable -> L13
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
