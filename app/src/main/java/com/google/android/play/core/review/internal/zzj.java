package com.google.android.play.core.review.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f34599a;

    zzj() {
        this.f34599a = null;
    }

    protected abstract void a();

    final TaskCompletionSource b() {
        return this.f34599a;
    }

    public final void c(Exception r3) {
        TaskCompletionSource r4 = this.f34599a;
        if (r4 == null) goto L6;
        r4.trySetException(r3);
        return;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        c(e);
    }

    public zzj(TaskCompletionSource r3) {
        this.f34599a = r3;
    }
}
