package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
final class zzz extends zzv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzaf f34762b;

    zzz(zzaf r3) {
        this.f34762b = r3;
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzv
    public final void c() {
        Object r3 = zzaf.g(this.f34762b);
        monitor-enter(r3);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (zzaf.i(this.f34762b).get() > 0) goto L7;
    L14:
        zzaf r4 = this.f34762b;     // Catch: Throwable -> L12
        if (zzaf.d(r4) == null) goto L17;
        zzaf.f(r4).d("Unbind from service.", new Object[0]);     // Catch: Throwable -> L12
        zzaf r5 = this.f34762b;     // Catch: Throwable -> L12
        zzaf.a(r5).unbindService(zzaf.b(r5));     // Catch: Throwable -> L12
        zzaf.l(this.f34762b, false);     // Catch: Throwable -> L12
        zzaf.m(this.f34762b, null);     // Catch: Throwable -> L12
        zzaf.k(this.f34762b, null);     // Catch: Throwable -> L12
    L17:
        zzaf.o(this.f34762b);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        return;
    L7:
        if (zzaf.i(this.f34762b).decrementAndGet() <= 0) goto L14;
        zzaf.f(this.f34762b).d("Leaving the connection open for other ongoing calls.", new Object[0]);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
    }
}
