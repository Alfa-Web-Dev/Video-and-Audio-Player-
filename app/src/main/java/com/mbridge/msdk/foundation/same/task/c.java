package com.mbridge.msdk.foundation.same.task;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ThreadPoolExecutor f54069a;

    class a implements ThreadFactory {
        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable r3) {
            Thread r4 = new Thread(r3);
            r4.setName("mb-task-loader-thread");
            return r4;
        }
    }

    static {
    }

    private static ThreadFactory a() {
        return new a();
    }

    public static ThreadPoolExecutor b() {
        c();
        if (f54069a != null) goto L6;
        int r3 = (Runtime.getRuntime().availableProcessors() * 2) + 1;
        f54069a = new ThreadPoolExecutor(r3, r3, 10, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), a(), new ThreadPoolExecutor.DiscardPolicy());
        f54069a.allowCoreThreadTimeOut(true);
    L6:
        return f54069a;
    }

    private static void c() {
        if (f54069a != null) goto L26;
        int r4 = a(10, "c_t_l_t_p_c");
        int r3 = a(50, "c_t_l_t_p_m");
        int r5 = a(5, "c_t_l_t_p_t");
        if (r3 >= r4) goto L8;
        int r6 = r4;
    L23:
    L12:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L25;
        q0.b("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor failed ", e);
        return;
    L25:
        return;
    L10:
        if (MBridgeConstans.DEBUG == false) goto L14;
        q0.a("CommonTaskLoaderThreadPool", "create ThreadPoolExecutor for core " + r4 + " max " + r6 + " timeout " + r5);     // Catch: Exception -> L12
    L14:
        long r7 = r5;
        if (r7 > 0) goto L17;
        r7 = 1;
    L17:
        f54069a = new ThreadPoolExecutor(r4, r6, r7, TimeUnit.SECONDS, new LinkedBlockingDeque(), a(), new ThreadPoolExecutor.DiscardPolicy());     // Catch: Exception -> L12
        f54069a.allowCoreThreadTimeOut(true);     // Catch: Exception -> L12
        return;
    L8:
        r6 = r3;
        goto L23
    }

    private static int a(int r3, String r4) {
        int r5 = s0.a().b(r4, r3);     // Catch: Exception -> L6
        if (r5 <= 0) goto L10;
        return r5;
    L10:
        return r3;
    L6:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L10;
        q0.b("CommonTaskLoaderThreadPool", e.getMessage());
        goto L10
    }
}
