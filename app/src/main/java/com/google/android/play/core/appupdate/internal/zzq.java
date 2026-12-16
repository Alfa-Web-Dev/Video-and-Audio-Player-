package com.google.android.play.core.appupdate.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zzq extends zzn {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f34220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzn f34221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzx f34222d;

    zzq(zzx r3, TaskCompletionSource r4, TaskCompletionSource r5, zzn r6) {
        this.f34222d = r3;
        this.f34220b = r5;
        this.f34221c = r6;
        super(r4);
    }

    @Override // com.google.android.play.core.appupdate.internal.zzn
    public final void a() {
        Object r3 = zzx.g(this.f34222d);
        monitor-enter(r3);
        zzx.n(this.f34222d, this.f34220b);     // Catch: Throwable -> L7
        if (zzx.i(this.f34222d).getAndIncrement() <= 0) goto L9;
        zzx.f(this.f34222d).d("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L7
    L9:
        zzx.p(this.f34222d, this.f34221c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
