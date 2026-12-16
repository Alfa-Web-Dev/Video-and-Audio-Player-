package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile Executor f54125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static FastKV.c f54126b;

    class a implements FastKV.c {
        a() {
        }

        @Override // com.mbridge.msdk.foundation.tools.FastKV.c
        public void a(String r3, String r4) {
            if (MBridgeConstans.DEBUG == false) goto L6;
            q0.c("FastKVConfig", r3 + " " + r4);
            return;
        }

        @Override // com.mbridge.msdk.foundation.tools.FastKV.c
        public void b(String r3, Exception r4) {
            if (MBridgeConstans.DEBUG == false) goto L6;
            q0.b("FastKVConfig", r3, r4);
            return;
        }

        @Override // com.mbridge.msdk.foundation.tools.FastKV.c
        public void a(String r3, Exception r4) {
            if (MBridgeConstans.DEBUG == false) goto L6;
            q0.c("FastKVConfig", r3, r4);
            return;
        }
    }

    class b implements ThreadFactory {
        b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            return new Thread(r3, "mb-sp-handler");
        }
    }

    static {
        f54126b = new a();
    }

    private c0() {
    }

    static Executor a() {
        if (f54125a != null) goto L16;
        monitor-enter(c0.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (f54125a != null) goto L11;
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(4, 4, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new b(), new ThreadPoolExecutor.DiscardPolicy());     // Catch: Throwable -> L9
        r3.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L9
        f54125a = r3;     // Catch: Throwable -> L9
    L11:
        monitor-exit(c0.class);     // Catch: Throwable -> L9
    L16:
        return f54125a;
    }
}
