package com.mbridge.msdk.config.component.nori.monitor;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f52365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f52366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f52367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HandlerThread f52368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Runnable f52369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.a f52370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.result.a f52371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.b f52372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.retry.b f52373i;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f52374a;

        a(b r3) {
            this.f52374a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            q0.b("MonitorNetworkTimeout", "超时结束触发");
            if (b.a(this.f52374a) != null) goto L5;
        L7:
            this.f52374a.e();
            return;
        L5:
            if (b.b(this.f52374a).h() == true) goto L7;
            b.c(this.f52374a);
            b.a(this.f52374a).d(b.b(this.f52374a));
            goto L7
        }
    }

    public b(long r5) {
        this.f52366b = false;
        if (this.f52365a >= 0) goto L6;
        this.f52365a = 30;
        return;
    L6:
        this.f52365a = r5;
    }

    static /* synthetic */ com.mbridge.msdk.config.component.common.network.a a(b r3) {
        return r3.f52370f;
    }

    static /* synthetic */ com.mbridge.msdk.config.component.common.network.result.a b(b r3) {
        return r3.f52371g;
    }

    static /* synthetic */ void c(b r3) {
        r3.a();
    }

    public void d() {
        if (this.f52366b == false) goto L6;
        q0.d("MonitorNetworkTimeout", "已经启动监控条件 不满足");
        return;
    L6:
        this.f52366b = true;
        HandlerThread r3 = new HandlerThread("NetComponentThread");     // Catch: Exception -> L9
        this.f52368d = r3;     // Catch: Exception -> L9
        r3.start();     // Catch: Exception -> L9
        this.f52367c = new Handler(this.f52368d.getLooper());     // Catch: Exception -> L9
        c();     // Catch: Exception -> L9
    L12:
        if (this.f52367c != null) goto L16;
        e();
        com.mbridge.msdk.config.component.common.network.a r4 = this.f52370f;
        if (r4 == null) goto L16;
        r4.d(this.f52371g);
    L16:
        q0.c("MonitorNetworkTimeout", "开始网络请求，超时时间：" + this.f52365a + "ms");
        Handler r5 = this.f52367c;
        if (r5 == null) goto L24;
        Runnable r6 = this.f52369e;
        if (r6 == null) goto L25;
        r5.postDelayed(r6, this.f52365a * 1000);
        return;
    L25:
        return;
    L24:
        return;
    L9:
        e = move-exception;
        q0.b("MonitorNetworkTimeout", "初始化MonitorPlayerTimeout失败：" + e.getMessage());
        this.f52367c = new Handler(Looper.getMainLooper());
        c();
        goto L12
    }

    public void e() {
        if (this.f52366b == true) goto L5;
        return;
    L5:
        this.f52366b = false;
        Handler r3 = this.f52367c;
        if (r3 == null) goto L10;
        Runnable r4 = this.f52369e;
        if (r4 == null) goto L10;
        r3.removeCallbacks(r4);
    L10:
        q0.c("MonitorNetworkTimeout", "停止net超时监控");
    }

    private void c() {
        this.f52369e = new a(this);
    }

    public void a(com.mbridge.msdk.config.component.common.network.b r3) {
        this.f52372h = r3;
    }

    public void b() {
        e();     // Catch: Exception -> L6
        Handler r3 = this.f52367c;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        r3.removeCallbacksAndMessages(null);     // Catch: Exception -> L6
        this.f52367c = null;     // Catch: Exception -> L6
    L8:
        HandlerThread r4 = this.f52368d;     // Catch: Exception -> L6
        if (r4 != null) goto L30;
    L23:
        this.f52369e = null;     // Catch: Exception -> L6
        this.f52366b = false;     // Catch: Exception -> L6
        q0.c("MonitorNetworkTimeout", "MonitorNetworkTimeout资源已完全清理");     // Catch: Exception -> L6
        return;
    L30:
        r4.quitSafely();     // Catch: Throwable -> L12 Exception -> L14 InterruptedException -> L16
        this.f52368d.join(1000);     // Catch: Throwable -> L12 Exception -> L14 InterruptedException -> L16
    L20:
        this.f52368d = null;     // Catch: Exception -> L6
    L16:
        e = move-exception;
        q0.d("MonitorNetworkTimeout", "等待HandlerThread退出时被中断：" + e.getMessage());     // Catch: Throwable -> L12
        Thread.currentThread().interrupt();     // Catch: Throwable -> L12
    L14:
        e = move-exception;
        q0.b("MonitorNetworkTimeout", "清理HandlerThread时发生异常：" + e.getMessage());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        this.f52368d = null;     // Catch: Exception -> L6
        throw th;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        q0.b("MonitorNetworkTimeout", "销毁MonitorNetworkTimeout时发生异常：" + e.getMessage());
    }

    public void a(com.mbridge.msdk.config.component.common.network.retry.b r3) {
        this.f52373i = r3;
    }

    private void a() {
    L6:
        e = move-exception;
        q0.b("MonitorNetworkTimeout", "取消任务时发生异常：" + e.getMessage());
        return;
    L4:
        if (this.f52372h == null) goto L9;
        q0.c("MonitorNetworkTimeout", "取消网络请求");     // Catch: Exception -> L6
        this.f52372h.a();     // Catch: Exception -> L6
    L9:
        if (this.f52373i == null) goto L16;
        q0.c("MonitorNetworkTimeout", "取消重试任务");     // Catch: Exception -> L6
        this.f52373i.a();     // Catch: Exception -> L6
        return;
    }

    public void a(com.mbridge.msdk.config.component.common.network.result.a r3) {
        this.f52371g = r3;
    }

    public void a(com.mbridge.msdk.config.component.common.network.a r3) {
        this.f52370f = r3;
    }
}
