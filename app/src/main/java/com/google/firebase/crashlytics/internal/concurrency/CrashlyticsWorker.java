package com.google.firebase.crashlytics.internal.concurrency;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class CrashlyticsWorker implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f42192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f42193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Task f42194c;

    CrashlyticsWorker(ExecutorService r3) {
        this.f42193b = new Object();
        this.f42194c = Tasks.forResult(null);
        this.f42192a = r3;
    }

    public static /* synthetic */ Task a(Runnable r3, Task r4) {
        r3.run();
        return Tasks.forResult(null);
    }

    public static /* synthetic */ Task b(Callable r3, Task r4) {
        return (Task) r3.call();
    }

    public ExecutorService c() {
        return this.f42192a;
    }

    public Task d(final Runnable r5) {
        Object r3 = this.f42193b;
        monitor-enter(r3);
        Task r6 = this.f42194c.continueWithTask(this.f42192a, new c(r5));     // Catch: Throwable -> L7
        this.f42194c = r6;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    public Task e(final Callable r5) {
        Object r3 = this.f42193b;
        monitor-enter(r3);
        Task r6 = this.f42194c.continueWithTask(this.f42192a, new b(r5));     // Catch: Throwable -> L7
        this.f42194c = r6;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r6;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable r3) {
        this.f42192a.execute(r3);
    }
}
