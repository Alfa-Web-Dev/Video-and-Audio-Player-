package com.mbridge.msdk.tracker;

import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile ThreadPoolExecutor f56984a;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j f56985a;

        a(j r3) {
            this.f56985a = r3;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            return new Thread(r3, "MBridgeTrackThread");
        }
    }

    private static final class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f56986a;

        public b(Runnable r3) {
            this.f56986a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (y.b(this.f56986a) == true) goto L15;
            this.f56986a.run();     // Catch: Exception -> L7
            return;
        L7:
            e = move-exception;
            if (com.mbridge.msdk.tracker.a.f56954a == false) goto L14;
            Log.e("TrackManager", "execute error", e);
            return;
        L14:
            return;
        }
    }

    public j() {
    }

    public void a(Runnable r3) {
        if (this.f56984a != null) goto L6;
        this.f56984a = a();
    L6:
        if (this.f56984a.isShutdown() == false) goto L8;
        return;
    L8:
        this.f56984a.execute(new b(r3));
    }

    private ThreadPoolExecutor a() {
        return new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(this), new ThreadPoolExecutor.DiscardPolicy());
    }
}
