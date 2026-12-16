package com.mbridge.msdk.foundation.same.threadpool;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ThreadPoolExecutor f54070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadPoolExecutor f54071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f54072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static ThreadPoolExecutor f54073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static ThreadPoolExecutor f54074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static ThreadPoolExecutor f54075f;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.threadpool.a$a, reason: collision with other inner class name */
    class ThreadFactoryC0262a implements ThreadFactory {
        ThreadFactoryC0262a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r3) {
            Thread r4 = Executors.defaultThreadFactory().newThread(r3);
            r4.setName("BitmapThreadPool");
            return r4;
        }
    }

    class b implements ThreadFactory {
        b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r3) {
            Thread r4 = Executors.defaultThreadFactory().newThread(r3);
            r4.setName("CommonThreadPool");
            return r4;
        }
    }

    class c implements ThreadFactory {
        c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r3) {
            Thread r4 = Executors.defaultThreadFactory().newThread(r3);
            r4.setName("NwtThreadPool");
            return r4;
        }
    }

    class d implements ThreadFactory {
        d() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r3) {
            Thread r4 = Executors.defaultThreadFactory().newThread(r3);
            r4.setName("ReportThreadPool");
            return r4;
        }
    }

    class e implements ThreadFactory {
        e() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r3) {
            Thread r4 = new Thread(r3);
            r4.setName("rv-load-tread");
            return r4;
        }
    }

    private static class f extends Handler {
        public f() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message r3) {
            super.handleMessage(r3);
        }
    }

    static {
    }

    public static ThreadPoolExecutor a() {
        if (f54071b != null) goto L6;
        ThreadFactoryC0262a r8 = new ThreadFactoryC0262a();
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(2, 5, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(10), r8, new ThreadPoolExecutor.DiscardPolicy());
        f54071b = r3;
        r3.allowCoreThreadTimeOut(true);
    L6:
        return f54071b;
    }

    public static ThreadPoolExecutor b() {
        if (f54070a != null) goto L6;
        b r8 = new b();
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(5, 25, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(100), r8, new ThreadPoolExecutor.DiscardPolicy());
        f54070a = r3;
        r3.allowCoreThreadTimeOut(true);
    L6:
        return f54070a;
    }

    public static Handler c() {
        if (f54072c != null) goto L6;
        f54072c = new f();
    L6:
        return f54072c;
    }

    public static ThreadPoolExecutor d() {
        if (f54073d != null) goto L6;
        c r8 = new c();
        f54073d = new ThreadPoolExecutor(1, 1, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(1), r8, new ThreadPoolExecutor.DiscardPolicy());
    L6:
        return f54073d;
    }

    public static ThreadPoolExecutor e() {
        if (f54074e != null) goto L6;
        d r8 = new d();
        ThreadPoolExecutor r3 = new ThreadPoolExecutor(5, 15, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(100), r8, new ThreadPoolExecutor.DiscardPolicy());
        f54074e = r3;
        r3.allowCoreThreadTimeOut(true);
    L6:
        return f54074e;
    }

    public static ThreadPoolExecutor f() {
        if (f54075f != null) goto L6;
        e r8 = new e();
        int r3 = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor r4 = new ThreadPoolExecutor(r3, r3 * 2, 10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(30), r8, new ThreadPoolExecutor.DiscardPolicy());
        f54075f = r4;
        r4.allowCoreThreadTimeOut(true);
    L6:
        return f54075f;
    }
}
