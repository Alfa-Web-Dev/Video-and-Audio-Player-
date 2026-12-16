package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
public final class zzbg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile zzbs f98414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile zzp f98415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f98416c;

    public final int a() {
        if (this.f98415b == null) goto L7;
        return this.f98415b.g();
    L7:
        if (this.f98414a != null) goto L9;
        return 0;
    L9:
        return this.f98414a.zzx();
    }

    public final zzp b() {
        if (this.f98415b != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.f98415b == null) goto L15;
        zzp r3 = this.f98415b;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L15:
        if (this.f98414a != null) goto L17;
        this.f98415b = zzp.f98531b;     // Catch: Throwable -> L12
    L18:
        zzp r4 = this.f98415b;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r4;
    L17:
        this.f98415b = this.f98414a.zzt();     // Catch: Throwable -> L12
        goto L18
    L5:
        return this.f98415b;
    }

    protected final void c(zzbs r3) {
        if (this.f98414a != null) goto L23;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L7:
        if (this.f98414a == null) goto L20;
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L20:
        this.f98414a = r3;     // Catch: Throwable -> L10 zzbe -> L14
        this.f98415b = zzp.f98531b;     // Catch: Throwable -> L10 zzbe -> L14
    L16:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L15:
        this.f98416c = true;     // Catch: Throwable -> L10
        this.f98414a = r3;     // Catch: Throwable -> L10
        this.f98415b = zzp.f98531b;     // Catch: Throwable -> L10
        goto L16
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzbg) == true) goto L9;
        return false;
    L9:
        zzbg r4 = (zzbg) r3;
        zzbs r5 = this.f98414a;
        zzbs r6 = r4.f98414a;
        if (r5 != null) goto L15;
        if (r6 != null) goto L15;
        return b().equals(r4.b());
    L15:
        if (r5 == null) goto L20;
        if (r6 == null) goto L20;
        return r5.equals(r6);
    L20:
        if (r5 == null) goto L23;
        r4.c(r5.zzu());
        return r5.equals(r4.f98414a);
    L23:
        c(r6.zzu());
        return this.f98414a.equals(r6);
    }

    public final int hashCode() {
        return 1;
    }
}
