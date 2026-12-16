package com.mbridge.msdk.config.component.load.downloader.core;

import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import android.os.HandlerThread;
import com.mbridge.msdk.thrid.okhttp.v;
import com.mbridge.msdk.thrid.okhttp.w;
import java.util.ArrayList;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile l f52173e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f52174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.f f52175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.database.c f52176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile v f52177d;

    class a implements com.mbridge.msdk.config.component.load.downloader.database.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f52178a;

        a(l r3) {
            this.f52178a = r3;
        }

        @Override // com.mbridge.msdk.config.component.load.downloader.database.d
        public SQLiteDatabase getWritableDatabase() {
            return com.mbridge.msdk.config.component.database.a.a().a(true);
        }
    }

    private l() {
        this.f52174a = 4096;
    }

    public static l c() {
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(f52173e) == false) goto L16;
        monitor-enter(l.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(f52173e) == false) goto L11;
        f52173e = new l();     // Catch: Throwable -> L9
    L11:
        monitor-exit(l.class);     // Catch: Throwable -> L9
    L16:
        return f52173e;
    }

    private void e() {
        HandlerThread r3 = new HandlerThread("mb_db_thread");
        r3.start();
        this.f52176c = new com.mbridge.msdk.config.component.load.downloader.database.a(new Handler(r3.getLooper()), new a(this));
    }

    public int a() {
        return this.f52174a;
    }

    public com.mbridge.msdk.config.component.load.downloader.database.c b() {
        return this.f52176c;
    }

    public v d() {
        if (this.f52177d != null) goto L6;
        ArrayList r3 = new ArrayList();
        r3.add(w.f56843c);
        com.mbridge.msdk.thrid.okhttp.m r4 = new com.mbridge.msdk.thrid.okhttp.m(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), com.mbridge.msdk.thrid.okhttp.internal.c.a("OkHttp Dispatcher", false)));
        r4.a(this.f52175b.f());
        r4.b(this.f52175b.g());
        v.b r5 = new v.b();
        long r6 = this.f52175b.a();
        TimeUnit r7 = TimeUnit.MILLISECONDS;
        this.f52177d = r5.b(r6, r7).d(this.f52175b.a(), r7).e(this.f52175b.d(), r7).a(r4).c(this.f52175b.b(), r7).b(true).a(new com.mbridge.msdk.thrid.okhttp.i(32, 5, TimeUnit.MINUTES)).a(r3).a();
    L6:
        return this.f52177d;
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.f r3) {
        this.f52175b = r3;
        e();
    }
}
