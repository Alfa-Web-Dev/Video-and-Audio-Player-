package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HandlerThread f24331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Queue<c> f24332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<Message> f24333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Handler f24334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f24335e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private /* synthetic */ p f24336a;

        a(p r3) {
            this.f24336a = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
        L3:
            if (p.d(this.f24336a).isEmpty() == true) goto L9;
            if (p.b(this.f24336a) == null) goto L3;
            p.b(this.f24336a).sendMessageAtFrontOfQueue((Message) p.d(this.f24336a).poll());     // Catch: Throwable -> L15
        L9:
            if (p.c(this.f24336a).isEmpty() == true) goto L14;
            c r3 = (c) p.c(this.f24336a).poll();
            if (p.b(this.f24336a) == null) goto L9;
            p.b(this.f24336a).sendMessageAtTime(r3.f24340a, r3.f24341b);     // Catch: Throwable -> L16
            goto L9
        }
    }

    class b extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile int f24337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f24338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private /* synthetic */ p f24339c;

        b(p r3, String r4) {
            this.f24339c = r3;
            super(r4);
            this.f24337a = 0;
            this.f24338b = false;
        }

        /* JADX INFO: Infinite loop detected, blocks: 19, insns: 0 */
        @Override // android.os.HandlerThread
        protected final void onLooperPrepared() {
            super.onLooperPrepared();
            Object r3 = p.a(this.f24339c);
            monitor-enter(r3);
            p.a(this.f24339c, new Handler());     // Catch: Throwable -> L18
            monitor-exit(r3);     // Catch: Throwable -> L18
            p.b(this.f24339c).post(new a(this.f24339c));
        L26:
            Looper.loop();     // Catch: Throwable -> L9
        L9:
            th = move-exception;
            com.apm.insight.b.f.a(com.apm.insight.e.g()).a().c();     // Catch: Throwable -> L21
            if (this.f24337a >= 5) goto L14;
            com.apm.insight.c.a();     // Catch: Throwable -> L21
            j.a(th, "NPTH_CATCH");     // Catch: Throwable -> L21
        L16:
            this.f24337a++;     // Catch: Throwable -> L21
            goto L26
        L14:
            if (this.f24338b == true) goto L16;
            this.f24338b = true;     // Catch: Throwable -> L21
            com.apm.insight.c.a();     // Catch: Throwable -> L21
            j.a(new RuntimeException(), "NPTH_ERR_MAX");     // Catch: Throwable -> L21
        L18:
            th = move-exception;
            throw th;
        }
    }

    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Message f24340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f24341b;

        c(Message r3, long r4) {
            this.f24340a = r3;
            this.f24341b = r4;
        }
    }

    static {
        new AnonymousClass1();
        new AnonymousClass2();
    }

    public p(String r3) {
        this.f24332b = new ConcurrentLinkedQueue();
        this.f24333c = new ConcurrentLinkedQueue();
        this.f24335e = new Object();
        this.f24331a = new b(this, r3);
    }

    static /* synthetic */ Handler a(p r3, Handler r4) {
        r3.f24334d = r4;
        return r4;
    }

    static /* synthetic */ Handler b(p r3) {
        return r3.f24334d;
    }

    static /* synthetic */ Queue c(p r3) {
        return r3.f24332b;
    }

    static /* synthetic */ Queue d(p r3) {
        return r3.f24333c;
    }

    static /* synthetic */ Object a(p r3) {
        return r3.f24335e;
    }

    public final void b() {
        this.f24331a.start();
    }

    public final HandlerThread c() {
        return this.f24331a;
    }

    private Message b(Runnable r3) {
        return Message.obtain(this.f24334d, r3);
    }

    @Nullable
    public final Handler a() {
        return this.f24334d;
    }

    private boolean b(Message r5, long r6) {
        if (this.f24334d != null) goto L20;
        Object r3 = this.f24335e;
        monitor-enter(r3);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (this.f24334d != null) goto L13;
        this.f24332b.add(new c(r5, r6));     // Catch: Throwable -> L11
        monitor-exit(r3);     // Catch: Throwable -> L11
        return true;
    L13:
        monitor-exit(r3);     // Catch: Throwable -> L11
    L20:
        return this.f24334d.sendMessageAtTime(r5, r6);
    L19:
        return true;
    }

    public final boolean a(Runnable r3) {
        return a(b(r3), 0);
    }

    public final boolean a(Runnable r3, long r4) {
        return a(b(r3), r4);
    }

    private boolean a(Message r4, long r5) {
        if (r5 >= 0) goto L6;
        r5 = 0;
    L6:
        return b(r4, SystemClock.uptimeMillis() + r5);
    }
}
