package org.chromium.base;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes7.dex */
final class zzy extends zzx implements MessageQueue.IdleHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f97689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f97690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f97691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f97692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f97693f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f97694g;

    /* synthetic */ zzy(zzac r3) {
    }

    private final void c() {
        if (TraceEvent.l() == false) goto L9;
        if (this.f97694g == true) goto L9;
        this.f97689b = SystemClock.elapsedRealtime();
        Looper.myQueue().addIdleHandler(this);
        this.f97694g = true;
        zzn.b("TraceEvt_LooperMonitor", "attached idle handler", new Object[0]);
        return;
    L9:
        if (this.f97694g == true) goto L11;
        return;
    L11:
        if (TraceEvent.l() == true) goto L15;
        Looper.myQueue().removeIdleHandler(this);
        this.f97694g = false;
        zzn.b("TraceEvt_LooperMonitor", "detached idle handler", new Object[0]);
        return;
    }

    private static void d(int r3, String r4) {
        TraceEvent.e("TraceEvent.LooperMonitor:IdleStats", r4);
        Log.println(r3, "cn_TraceEvt_LooperMonitor", r4);
    }

    @Override // org.chromium.base.zzx
    final void a(String r5) {
        if (this.f97693f != 0) goto L5;
        TraceEvent.c("Looper.queueIdle", null, 0);
    L5:
        this.f97690c = SystemClock.elapsedRealtime();
        c();
        super.a(r5);
    }

    @Override // org.chromium.base.zzx
    final void b(String r5) {
        long r3 = SystemClock.elapsedRealtime() - this.f97690c;
        if (r3 <= 16) goto L5;
        d(5, "observed a task that took " + r3 + "ms: " + r5);
    L5:
        super.b(r5);
        c();
        this.f97691d++;
        this.f97693f++;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        long r3 = SystemClock.elapsedRealtime();
        long r4 = this.f97689b;
        if (r4 != 0) goto L5;
        this.f97689b = r3;
        r4 = r3;
    L5:
        long r5 = r3 - r4;
        this.f97692e++;
        TraceEvent.b("Looper.queueIdle", this.f97693f + " tasks since last idle.");
        if (r5 <= 48) goto L8;
        d(3, this.f97691d + " tasks and " + this.f97692e + " idles processed so far, " + this.f97693f + " tasks bursted and " + r5 + "ms elapsed since last idle");
    L8:
        this.f97689b = r3;
        this.f97693f = 0;
        return true;
    }
}
