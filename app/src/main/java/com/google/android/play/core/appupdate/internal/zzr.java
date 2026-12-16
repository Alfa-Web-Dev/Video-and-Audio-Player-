package com.google.android.play.core.appupdate.internal;

/* JADX INFO: loaded from: classes4.dex */
final class zzr extends zzn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzx f34223b;

    zzr(zzx r3) {
        this.f34223b = r3;
    }

    @Override // com.google.android.play.core.appupdate.internal.zzn
    public final void a() {
        Object r3 = zzx.g(this.f34223b);
        monitor-enter(r3);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (zzx.i(this.f34223b).get() > 0) goto L7;
    L14:
        zzx r4 = this.f34223b;     // Catch: Throwable -> L12
        if (zzx.d(r4) == null) goto L17;
        zzx.f(r4).d("Unbind from service.", new Object[0]);     // Catch: Throwable -> L12
        zzx r5 = this.f34223b;     // Catch: Throwable -> L12
        zzx.a(r5).unbindService(zzx.b(r5));     // Catch: Throwable -> L12
        zzx.l(this.f34223b, false);     // Catch: Throwable -> L12
        zzx.m(this.f34223b, null);     // Catch: Throwable -> L12
        zzx.k(this.f34223b, null);     // Catch: Throwable -> L12
    L17:
        zzx.o(this.f34223b);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L7:
        if (zzx.i(this.f34223b).decrementAndGet() <= 0) goto L14;
        zzx.f(this.f34223b).d("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
    }
}
