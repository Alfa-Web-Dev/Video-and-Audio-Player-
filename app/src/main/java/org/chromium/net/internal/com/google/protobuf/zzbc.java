package org.chromium.net.internal.com.google.protobuf;

/* JADX INFO: loaded from: classes7.dex */
final class zzbc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzbs f98396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzag f98397b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile zzp f98398c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected volatile zzbs f98399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f98400e;

    zzbc(zzbs r3) {
        if (r3 == null) goto L7;
        this.f98399d = r3;
        this.f98396a = r3.zzu();
        this.f98397b = zzag.a();
        this.f98398c = null;
        this.f98400e = false;
        return;
    L7:
        throw new IllegalArgumentException("message cannot be null");
    }

    final int a() {
        if (this.f98398c == null) goto L7;
        return this.f98398c.g();
    L7:
        return this.f98399d.zzx();
    }

    final zzp b() {
        if (this.f98398c != null) goto L5;
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (this.f98398c == null) goto L14;
        zzp r3 = this.f98398c;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r3;
    L14:
        this.f98398c = this.f98399d.zzt();     // Catch: Throwable -> L12
        zzp r4 = this.f98398c;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return r4;
    L5:
        return this.f98398c;
    }

    final zzbs c() {
    L22:
        zzag.c();
        return this.f98396a;
    L3:
        if (this.f98399d != null) goto L11;
        monitor-enter(this);     // Catch: zzbe -> L22
    L12:
        th = move-exception;
        throw th;     // Catch: zzbe -> L22
    L7:
        if (this.f98400e == true) goto L19;
        zzag.c();     // Catch: Throwable -> L12 zzbe -> L14
        this.f98399d = (zzbs) this.f98396a.zzJ().a(this.f98398c, this.f98397b);     // Catch: Throwable -> L12 zzbe -> L14
        monitor-exit(this);     // Catch: Throwable -> L12
        goto L11
    L14:
        e = move-exception;
        this.f98400e = true;     // Catch: Throwable -> L12
        throw e;     // Catch: Throwable -> L12
    L19:
        throw new zzbe("Repeat access to corrupted lazy field");     // Catch: Throwable -> L12
    L11:
        return this.f98399d;
    }

    public final boolean equals(Object r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if (this != r4) goto L9;
        return true;
    L9:
        if ((r4 instanceof zzbc) == false) goto L22;
        zzbc r5 = (zzbc) r4;
        if (this.f98398c == null) goto L20;
        if (r5.f98398c == null) goto L20;
        if (this.f98397b != r5.f98397b) goto L20;
        if (this.f98398c.equals(r5.f98398c) == false) goto L20;
        return true;
    L20:
        return c().equals(r5.c());
    L22:
        return c().equals(r4);
    }

    public final int hashCode() {
        return c().hashCode();
    }

    public final String toString() {
        return c().toString();
    }
}
