package com.mbridge.msdk.foundation.same.report.crashreport;

import android.annotation.TargetApi;
import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public class c extends Thread {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile c f53952e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f53953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile b f53954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.foundation.same.report.crashreport.a f53955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f53956d;

    static /* synthetic */ class a {
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f53957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f53958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f53959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ c f53960d;

        private b(c r3) {
            this.f53960d = r3;
            this.f53957a = SystemClock.uptimeMillis();
        }

        static /* synthetic */ boolean a(b r3) {
            return r3.f53958b;
        }

        void b() {
            this.f53958b = false;
            this.f53959c = SystemClock.uptimeMillis();
            c.b(this.f53960d).postAtFrontOfQueue(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            c r3 = this.f53960d;
            monitor-enter(r3);
            this.f53958b = true;     // Catch: Throwable -> L8
            this.f53957a = SystemClock.uptimeMillis();     // Catch: Throwable -> L8
            monitor-exit(r3);     // Catch: Throwable -> L8
            return;
        L8:
            th = move-exception;
            throw th;
        }

        boolean a() {
            if (this.f53958b == true) goto L5;
            return true;
        L5:
            if ((this.f53957a - this.f53959c) >= c.a(this.f53960d)) goto L11;
            return false;
        L11:
            return true;
        }

        /* synthetic */ b(c r3, a r4) {
            this(r3);
        }
    }

    private c() {
        super("AnrMonitor-Thread");
        this.f53953a = new Handler(Looper.getMainLooper());
        this.f53956d = 5000;
    }

    static /* synthetic */ int a(c r3) {
        return r3.f53956d;
    }

    static /* synthetic */ Handler b(c r3) {
        return r3.f53953a;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    @TargetApi(16)
    public void run() {
        Process.setThreadPriority(10);
    L4:
        if (isInterrupted() == false) goto L6;
    L48:
        Thread.sleep(this.f53956d);     // Catch: Exception -> L43
        goto L4
    L6:
        if (this.f53954b == null) goto L9;
        if (b.a(this.f53954b) == false) goto L48;
    L9:
        monitor-enter(this);
        if (this.f53954b != null) goto L15;
        this.f53954b = new b(this, null);     // Catch: Throwable -> L13
    L15:
        this.f53954b.b();     // Catch: Throwable -> L13
        long r3 = this.f53956d;     // Catch: Throwable -> L13
        long r4 = SystemClock.uptimeMillis();     // Catch: Throwable -> L13
    L17:
        if (r3 <= 0) goto L24;
        wait(r3);     // Catch: Throwable -> L13 InterruptedException -> L20
    L22:
        r3 = ((long) this.f53956d) - (SystemClock.uptimeMillis() - r4);     // Catch: Throwable -> L13
    L20:
        e = move-exception;
        Log.w("AnrMonitor", e.toString());     // Catch: Throwable -> L13
        goto L22
    L24:
        if (this.f53954b.a() == false) goto L25;
        monitor-exit(this);     // Catch: Throwable -> L13
        if (Debug.isDebuggerConnected() == true) goto L4;
        if (Debug.waitingForDebugger() == true) goto L4;
        if (this.f53955c == null) goto L4;
        StackTraceElement[] r5 = Looper.getMainLooper().getThread().getStackTrace();
        this.f53955c.a(d.b(r5), r5);
        goto L4
    L25:
        com.mbridge.msdk.foundation.same.report.crashreport.a r6 = this.f53955c;     // Catch: Throwable -> L13
        if (r6 == null) goto L28;
        r6.a();     // Catch: Throwable -> L13
    L28:
        monitor-exit(this);     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        throw th;
    }

    public static c a() {
        if (f53952e != null) goto L16;
        monitor-enter(c.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f53952e != null) goto L11;
        f53952e = new c();     // Catch: Throwable -> L9
    L11:
        monitor-exit(c.class);     // Catch: Throwable -> L9
    L16:
        return f53952e;
    }

    public c a(int r3, com.mbridge.msdk.foundation.same.report.crashreport.a r4) {
        this.f53956d = r3;
        this.f53955c = r4;
        return this;
    }
}
