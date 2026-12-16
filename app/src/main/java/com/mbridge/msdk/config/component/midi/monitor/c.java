package com.mbridge.msdk.config.component.midi.monitor;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import androidx.media3.common.C;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f52301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f52302b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f52303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f52304d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f52305e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f52306f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f52307g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private HandlerThread f52308h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f52309i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Runnable f52310j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.mbridge.msdk.config.component.midi.monitor.a f52311k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f52312l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f52313m;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f52314a;

        a(c r3) {
            this.f52314a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.a(this.f52314a);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f52315a;

        b(c r3) {
            this.f52315a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.b(this.f52315a) == null) goto L5;
            c.b(this.f52315a).a("Video first frame render timeout : " + c.c(this.f52315a) + "ms");
        L5:
            this.f52315a.h();
        }
    }

    public c(int r3, String r4) {
        this.f52301a = 3;
        this.f52304d = false;
        this.f52305e = false;
        this.f52306f = false;
        this.f52312l = 0;
        this.f52313m = r4;
        if (r3 <= 0) goto L5;
        long r5 = r3;
    L6:
        this.f52302b = r5;
        this.f52301a = r3 / 1000;
        HandlerThread r6 = new HandlerThread("PlayerComponentThread");     // Catch: Exception -> L9
        this.f52308h = r6;     // Catch: Exception -> L9
        r6.start();     // Catch: Exception -> L9
        this.f52307g = new Handler(this.f52308h.getLooper());     // Catch: Exception -> L9
        d();     // Catch: Exception -> L9
        return;
    L9:
        e = move-exception;
        q0.b("MonitorPlayerTimeout", "初始化MonitorPlayerTimeout失败：" + e.getMessage());
        this.f52307g = new Handler(Looper.getMainLooper());
        d();
        return;
    L5:
        r5 = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
        goto L6
    }

    static /* synthetic */ void a(c r3) {
        r3.a();
    }

    static /* synthetic */ com.mbridge.msdk.config.component.midi.monitor.a b(c r3) {
        return r3.f52311k;
    }

    static /* synthetic */ long c(c r3) {
        return r3.f52302b;
    }

    private void d() {
        this.f52309i = new a(this);
        this.f52310j = new b(this);
    }

    public boolean e() {
        return this.f52304d;
    }

    public void f() {
        if (this.f52304d == true) goto L5;
        return;
    L5:
        if (this.f52306f == true) goto L18;
        this.f52306f = true;
        long r3 = System.currentTimeMillis() - this.f52303c;
        q0.c("MonitorPlayerTimeout", "第一帧播放完成，耗时：" + r3 + "ms");
        Handler r4 = this.f52307g;
        if (r4 == null) goto L13;
        Runnable r5 = this.f52310j;
        if (r5 == null) goto L13;
        r4.removeCallbacks(r5);
    L13:
        if (r3 <= this.f52302b) goto L15;
        q0.d("MonitorPlayerTimeout", "播放超时，但第一帧已播放，耗时：" + r3 + "ms");
    L15:
        h();
        return;
    }

    public void g() {
        if (this.f52307g != null) goto L8;
        h();
        com.mbridge.msdk.config.component.midi.monitor.a r3 = this.f52311k;
        if (r3 == null) goto L8;
        r3.a("playerHandler is null");
    L8:
        if (this.f52304d == false) goto L11;
        q0.d("MonitorPlayerTimeout", "已经启动监控条件 不满足");
        return;
    L11:
        this.f52304d = true;
        this.f52305e = false;
        this.f52306f = false;
        this.f52312l = 0;
        this.f52303c = System.currentTimeMillis();
        q0.c("MonitorPlayerTimeout", "开始播放超时监控，超时时间：" + this.f52302b + "ms");
        Handler r4 = this.f52307g;
        if (r4 == null) goto L16;
        Runnable r5 = this.f52310j;
        if (r5 == null) goto L16;
        r4.postDelayed(r5, this.f52302b);
    L16:
        a();
    }

    public void h() {
        if (this.f52304d == true) goto L5;
        return;
    L5:
        this.f52304d = false;
        Handler r3 = this.f52307g;
        if (r3 == null) goto L13;
        Runnable r4 = this.f52309i;
        if (r4 == null) goto L10;
        r3.removeCallbacks(r4);
    L10:
        Runnable r5 = this.f52310j;
        if (r5 == null) goto L13;
        this.f52307g.removeCallbacks(r5);
    L13:
        q0.c("MonitorPlayerTimeout", "停止播放超时监控");
    }

    private void a() {
        if (this.f52304d == true) goto L5;
    L39:
        q0.b("MonitorPlayerTimeout", "check 条件 不满足");
        return;
    L5:
        if (this.f52305e == true) goto L39;
        if (TextUtils.isEmpty(this.f52313m) == true) goto L39;
        String r3 = c();     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r3) == true) goto L23;
        this.f52305e = true;     // Catch: Exception -> L15
        q0.c("MonitorPlayerTimeout", "本地视频地址准备完成：" + r3);     // Catch: Exception -> L15
        com.mbridge.msdk.config.component.midi.monitor.a r4 = this.f52311k;     // Catch: Exception -> L15
        if (r4 == null) goto L17;
        r4.b(r3);     // Catch: Exception -> L15
    L17:
        Handler r5 = this.f52307g;     // Catch: Exception -> L15
        if (r5 == null) goto L42;
        Runnable r6 = this.f52309i;     // Catch: Exception -> L15
        if (r6 == null) goto L43;
        r5.removeCallbacks(r6);     // Catch: Exception -> L15
        return;
    L43:
        return;
    L42:
        return;
    L23:
        this.f52312l++;     // Catch: Exception -> L15
        q0.d("MonitorPlayerTimeout", "检查本地地址次数 " + this.f52312l);     // Catch: Exception -> L15
        if (this.f52312l < this.f52301a) goto L27;
        q0.d("MonitorPlayerTimeout", "检查本地地址次数已达上限，停止检查");     // Catch: Exception -> L15
        return;
    L27:
        Handler r7 = this.f52307g;     // Catch: Exception -> L15
        if (r7 == null) goto L44;
        Runnable r8 = this.f52309i;     // Catch: Exception -> L15
        if (r8 == null) goto L45;
        r7.postDelayed(r8, 1000);     // Catch: Exception -> L15
        return;
    L45:
        return;
    L44:
        return;
    L15:
        e = move-exception;
        q0.b("MonitorPlayerTimeout", "检查本地地址异常：" + e.getMessage());
        Handler r9 = this.f52307g;
        if (r9 == null) goto L46;
        Runnable r10 = this.f52309i;
        if (r10 == null) goto L47;
        r9.postDelayed(r10, 1000);
        return;
    L47:
        return;
    }

    private String c() {
    L9:
        e = move-exception;
        q0.b("MonitorPlayerTimeout", "获取本地视频地址异常：" + e.getMessage());
        return null;
    L5:
        if (this.f52313m.startsWith("file://") == false) goto L7;
    L11:
        File r3 = new File(this.f52313m.replace("file://", ""));     // Catch: Exception -> L9
        if (r3.exists() == true) goto L14;
    L18:
        if (this.f52313m.startsWith("http") == false) goto L28;
        com.mbridge.msdk.config.component.common.file.b r4 = com.mbridge.msdk.config.component.common.file.a.e(this.f52313m);     // Catch: Exception -> L9
        if (r4 == null) goto L22;
        String r5 = r4.a();     // Catch: Exception -> L9
    L23:
        File r6 = new File(r5.replace("file://", ""));     // Catch: Exception -> L9
        if (r6.exists() == false) goto L28;
        if (r6.isFile() == false) goto L28;
        return r5;
    L22:
        r5 = "";
    L28:
        return null;
    L14:
        if (r3.isFile() == false) goto L18;
        return this.f52313m;
    L7:
        if (this.f52313m.startsWith("/") == false) goto L18;
        goto L11
    }

    public void b() {
        h();     // Catch: Exception -> L6
        Handler r3 = this.f52307g;     // Catch: Exception -> L6
        if (r3 == null) goto L8;
        r3.removeCallbacksAndMessages(null);     // Catch: Exception -> L6
        this.f52307g = null;     // Catch: Exception -> L6
    L8:
        HandlerThread r4 = this.f52308h;     // Catch: Exception -> L6
        if (r4 != null) goto L30;
    L23:
        this.f52309i = null;     // Catch: Exception -> L6
        this.f52310j = null;     // Catch: Exception -> L6
        this.f52311k = null;     // Catch: Exception -> L6
        this.f52304d = false;     // Catch: Exception -> L6
        this.f52305e = false;     // Catch: Exception -> L6
        this.f52306f = false;     // Catch: Exception -> L6
        this.f52312l = 0;     // Catch: Exception -> L6
        q0.c("MonitorPlayerTimeout", "MonitorPlayerTimeout资源已完全清理");     // Catch: Exception -> L6
        return;
    L30:
        r4.quitSafely();     // Catch: Throwable -> L12 Exception -> L14 InterruptedException -> L16
        this.f52308h.join(1000);     // Catch: Throwable -> L12 Exception -> L14 InterruptedException -> L16
    L20:
        this.f52308h = null;     // Catch: Exception -> L6
    L16:
        e = move-exception;
        q0.d("MonitorPlayerTimeout", "等待HandlerThread退出时被中断：" + e.getMessage());     // Catch: Throwable -> L12
        Thread.currentThread().interrupt();     // Catch: Throwable -> L12
    L14:
        e = move-exception;
        q0.b("MonitorPlayerTimeout", "清理HandlerThread时发生异常：" + e.getMessage());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        this.f52308h = null;     // Catch: Exception -> L6
        throw th;     // Catch: Exception -> L6
    L6:
        e = move-exception;
        q0.b("MonitorPlayerTimeout", "销毁MonitorPlayerTimeout时发生异常：" + e.getMessage());
    }

    public void a(com.mbridge.msdk.config.component.midi.monitor.a r3) {
        this.f52311k = r3;
    }
}
