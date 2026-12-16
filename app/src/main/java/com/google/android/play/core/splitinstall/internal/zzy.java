package com.google.android.play.core.splitinstall.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
final class zzy extends zzv {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f34759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzv f34760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzaf f34761d;

    zzy(zzaf r3, TaskCompletionSource r4, TaskCompletionSource r5, zzv r6) {
        this.f34761d = r3;
        this.f34759b = r5;
        this.f34760c = r6;
        super(r4);
    }

    @Override // com.google.android.play.core.splitinstall.internal.zzv
    public final void c() {
        Object r3 = zzaf.g(this.f34761d);
        monitor-enter(r3);
        zzaf.n(this.f34761d, this.f34759b);     // Catch: Throwable -> L7
        if (zzaf.i(this.f34761d).getAndIncrement() <= 0) goto L9;
        zzaf.f(this.f34761d).d("Already connected to the service.", new Object[0]);     // Catch: Throwable -> L7
    L9:
        zzaf.p(this.f34761d, this.f34760c);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
