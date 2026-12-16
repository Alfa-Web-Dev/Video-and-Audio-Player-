package org.chromium.base.task;

import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: classes7.dex */
final class zzh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f97665a;

    zzh(Runnable r3, long r4, zzd r5) {
        this.f97665a = r3;
    }

    final void a(long r7) {
        TaskRunnerImpl.c(r7, this.f97665a, 0, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        TraceEvent r3 = TraceEvent.a("PreNativeTask.run", null);
        this.f97665a.run();     // Catch: Throwable -> L7
        if (r3 == null) goto L18;
        r3.close();
        return;
    L18:
        return;
    L7:
        th = move-exception;
        if (r3 != null) goto L16;
    L13:
        throw th;
    L16:
        r3.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }
}
