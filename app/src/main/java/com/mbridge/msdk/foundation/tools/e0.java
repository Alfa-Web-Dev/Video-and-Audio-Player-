package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public class e0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Runnable f54152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f54153b;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f54154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0 f54155b;

        a(e0 r3, Runnable r4) {
            this.f54155b = r3;
            this.f54154a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f54154a.run();     // Catch: Throwable -> L5 Exception -> L7
            e0.a(this.f54155b);
            return;
        L7:
            e = move-exception;
            if (MBridgeConstans.DEBUG == false) goto L11;
            q0.b("LimitExecutor", e.getMessage());     // Catch: Throwable -> L5
        L11:
            e0.a(this.f54155b);
            return;
        L5:
            th = move-exception;
            e0.a(this.f54155b);
            throw th;
        }
    }

    public e0() {
    }

    static /* synthetic */ void a(e0 r3) {
        r3.a();
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable r3) {
        monitor-enter(this);
    L6:
        th = move-exception;
        throw th;
    L4:
        if (this.f54152a != null) goto L9;
        this.f54152a = a(r3);     // Catch: Throwable -> L6
        c0.a().execute(this.f54152a);     // Catch: Throwable -> L6
    L11:
        monitor-exit(this);
        return;
    L9:
        if (this.f54153b != null) goto L11;
        this.f54153b = a(r3);     // Catch: Throwable -> L6
        goto L11
    }

    private Runnable a(Runnable r3) {
        return new a(this, r3);
    }

    private synchronized void a() {
        monitor-enter(this);
        Runnable r3 = this.f54153b;     // Catch: Throwable -> L7
        this.f54152a = r3;     // Catch: Throwable -> L7
        this.f54153b = null;     // Catch: Throwable -> L7
        if (r3 == null) goto L9;
        c0.a().execute(this.f54152a);     // Catch: Throwable -> L7
    L9:
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
