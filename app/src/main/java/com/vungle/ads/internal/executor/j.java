package com.vungle.ads.internal.executor;

import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.v;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends ThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f80575b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f80576a;

    static {
        new g();
    }

    public j(int r3, int r4, long r5, TimeUnit r6, BlockingQueue r7, c r8) {
        super(r3, r4, r5, r6, r7, r8);
        this.f80576a = r8;
        allowCoreThreadTimeOut(true);
    }

    public static final void b(j r3) {
        Intrinsics.h(r3, "this$0");
        StringBuilder r4 = l.a("submit error in ");
        r4.append(r3.a());
        new OutOfMemory(r4.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public static final void c(j r3) {
        Intrinsics.h(r3, "this$0");
        StringBuilder r4 = l.a("submit error with result in ");
        r4.append(r3.a());
        new OutOfMemory(r4.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final String a() {
        c r3 = this.f80576a;
        if (r3 == null) goto L8;
        String r4 = r3.f80558a;
        if (r4 == null) goto L10;
        return r4;
    L10:
        return "VungleThreadPoolExecutor";
    L8:
        return "VungleThreadPoolExecutor";
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        androidx.documentfile.provider.b.a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable r4) {
        Intrinsics.h(r4, "command");
        super.execute(g.a(r4, new g2.c(this)));     // Catch: OutOfMemoryError -> L5 Exception -> L7
        return;
    L7:
        e = move-exception;
        boolean r3 = v.f81488a;
        u.a("VungleThreadPool", "execute exception", e);
        return;
    L5:
        e = move-exception;
        StringBuilder r5 = l.a("execute error in ");
        r5.append(a());
        r5.append(": ");
        r5.append(e.getLocalizedMessage());
        String r6 = r5.toString();
        boolean r7 = v.f81488a;
        u.a("VungleThreadPool", r6, e);
        new OutOfMemory(r6).logErrorNoReturnValue$vungle_ads_release();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable r5) {
        Intrinsics.h(r5, "task");
        Future<?> r6 = super.submit(g.a(r5, new g2.d(this)));     // Catch: OutOfMemoryError -> L5 Exception -> L7
        Intrinsics.g(r6, "{\n            super.subm…\n            })\n        }");     // Catch: OutOfMemoryError -> L5 Exception -> L7
        return r6;
    L7:
        e = move-exception;
        boolean r3 = v.f81488a;
        u.a("VungleThreadPool", "submit exception", e);
        return new b(null);
    L5:
        e = move-exception;
        StringBuilder r4 = l.a("submit error in ");
        r4.append(a());
        r4.append(": ");
        r4.append(e.getLocalizedMessage());
        String r7 = r4.toString();
        boolean r8 = v.f81488a;
        u.a("VungleThreadPool", r7, e);
        new OutOfMemory(r7).logErrorNoReturnValue$vungle_ads_release();
        return new b(null);
    }

    public static final void a(j r3) {
        Intrinsics.h(r3, "this$0");
        StringBuilder r4 = l.a("execute error in ");
        r4.append(r3.a());
        new OutOfMemory(r4.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final void a(Runnable r4, Runnable r5) {
        Intrinsics.h(r4, "command");
        Intrinsics.h(r5, "fail");
        super.execute(g.a(r4, r5));     // Catch: OutOfMemoryError -> L5 Exception -> L7
        return;
    L7:
        e = move-exception;
        boolean r3 = v.f81488a;
        u.a("VungleThreadPool", "execute exception with fail", e);
        r5.run();
        return;
    L5:
        e = move-exception;
        StringBuilder r6 = l.a("execute error with fail in ");
        r6.append(a());
        r6.append(": ");
        r6.append(e.getLocalizedMessage());
        String r7 = r6.toString();
        boolean r8 = v.f81488a;
        u.a("VungleThreadPool", r7, e);
        new OutOfMemory(r7).logErrorNoReturnValue$vungle_ads_release();
        r5.run();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable r4, Object r5) {
        Intrinsics.h(r4, "task");
        Future r6 = super.submit(g.a(r4, new g2.b(this)), r5);     // Catch: OutOfMemoryError -> L5 Exception -> L7
        Intrinsics.g(r6, "{\n            super.subm…     }, result)\n        }");     // Catch: OutOfMemoryError -> L5 Exception -> L7
        return r6;
    L7:
        e = move-exception;
        boolean r7 = v.f81488a;
        u.a("VungleThreadPool", "submit exception with result", e);
        return new b(null);
    L5:
        e = move-exception;
        StringBuilder r8 = l.a("submit error with result in ");
        r8.append(a());
        r8.append(": ");
        r8.append(e.getLocalizedMessage());
        String r9 = r8.toString();
        boolean r3 = v.f81488a;
        u.a("VungleThreadPool", r9, e);
        new OutOfMemory(r9).logErrorNoReturnValue$vungle_ads_release();
        return new b(null);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Callable r5) {
        Intrinsics.h(r5, "task");
        Future r6 = super.submit(g.a(r5, new i(this)));     // Catch: OutOfMemoryError -> L5 Exception -> L7
        Intrinsics.g(r6, "override fun <T> submit(…Future<T>\n        }\n    }");     // Catch: OutOfMemoryError -> L5 Exception -> L7
        return r6;
    L7:
        e = move-exception;
        boolean r3 = v.f81488a;
        u.b("VungleThreadPool", "submit exception callable: " + e);
        return new b(null);
    L5:
        e = move-exception;
        StringBuilder r4 = l.a("submit error callable in ");
        r4.append(a());
        r4.append(": ");
        r4.append(e.getLocalizedMessage());
        String r7 = r4.toString();
        boolean r8 = v.f81488a;
        u.a("VungleThreadPool", r7, e);
        new OutOfMemory(r7).logErrorNoReturnValue$vungle_ads_release();
        return new b(null);
    }
}
