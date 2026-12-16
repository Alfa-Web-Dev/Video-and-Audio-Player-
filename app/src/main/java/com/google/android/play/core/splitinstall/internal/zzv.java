package com.google.android.play.core.splitinstall.internal;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zzv implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TaskCompletionSource f34755a;

    zzv() {
        this.f34755a = null;
    }

    final TaskCompletionSource a() {
        return this.f34755a;
    }

    public final void b(Exception r3) {
        TaskCompletionSource r4 = this.f34755a;
        if (r4 == null) goto L6;
        r4.trySetException(r3);
        return;
    }

    protected abstract void c();

    @Override // java.lang.Runnable
    public final void run() {
        c();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        b(e);
    }

    public zzv(TaskCompletionSource r3) {
        this.f34755a = r3;
    }
}
