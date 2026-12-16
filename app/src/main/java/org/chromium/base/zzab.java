package org.chromium.base;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import internal.J.N;
import org.chromium.base.task.PostTask;

/* JADX INFO: loaded from: classes7.dex */
final class zzab implements MessageQueue.IdleHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static zzab f97667b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f97668a;

    private zzab() {
    }

    static /* synthetic */ void a() {
        boolean r3 = N.MnfJQqTB();
        zzab r4 = f97667b;
        if (r4 != null) goto L8;
        if (r3 == false) goto L8;
        f97667b = new zzab();
        Looper.myQueue().addIdleHandler(f97667b);
        return;
    L8:
        if (r4 == null) goto L12;
        if (r3 == true) goto L13;
        Looper.myQueue().removeIdleHandler(f97667b);
        f97667b = null;
        return;
    L13:
        return;
    }

    public static void b() {
        PostTask.c(7, new zzaa(), null);
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        long r3 = SystemClock.elapsedRealtime();
        long r4 = this.f97668a;
        if (r4 != 0) goto L5;
    L6:
        this.f97668a = r3;
        TraceEvent.k();
        return true;
    L5:
        if ((r3 - r4) > 1000) goto L6;
        return true;
    }
}
