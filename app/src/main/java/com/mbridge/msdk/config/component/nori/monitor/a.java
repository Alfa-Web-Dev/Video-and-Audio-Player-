package com.mbridge.msdk.config.component.nori.monitor;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static boolean H;
    private static final AtomicInteger I = null;
    private static final AtomicInteger J = null;
    private long A;
    private long B;
    private long C;
    private long D;
    private long E;
    private Map<String, Object> F;
    private Map<String, Integer> G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f52339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f52340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f52341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f52342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f52343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f52344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f52345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f52346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f52347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f52348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f52349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f52350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f52351m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f52352n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f52353o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f52354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f52355q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f52356r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f52357s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f52358t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f52359u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f52360v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f52361w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f52362x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f52363y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f52364z;

    static {
        H = MBridgeConstans.DEBUG;
        I = new AtomicInteger(0);
        J = new AtomicInteger(0);
    }

    public a() {
        this.f52351m = 0;
        this.f52352n = 0;
        this.f52353o = 0;
        this.f52354p = 0;
        this.f52355q = 0;
        this.f52356r = 0;
        this.f52357s = 0;
        this.f52358t = 0;
        this.f52359u = 0;
        this.f52360v = 0;
        this.f52361w = 0;
        this.f52362x = 0;
        this.f52363y = 0;
        this.f52364z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
    }

    public void a(int r3, int r4, int r5) {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        HashMap r6 = new HashMap();
        this.G = r6;
        r6.put("threadPoolSize", Integer.valueOf(r3));
        this.G.put("activeThreads", Integer.valueOf(r4));
        this.G.put("queuedTasks", Integer.valueOf(r5));
    }

    public void b() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        l();
    }

    public void c() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52345g = (System.nanoTime() - this.f52355q) / 1000000;
    }

    public void d() {
    }

    public void e() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52355q = System.nanoTime();
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52344f = (System.nanoTime() - this.f52353o) / 1000000;
    }

    public void i() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52353o = System.nanoTime();
    }

    public Map<String, Object> j() {
        HashMap r3 = new HashMap();
        HashMap r4 = new HashMap();
        r4.put("isRetry", Boolean.valueOf(this.f52339a));
        r4.put("retryCount", Integer.valueOf(this.f52340b));
        r4.put("requestBodySize", Long.valueOf(this.f52341c));
        r4.put("responseBodySize", Long.valueOf(this.f52342d));
        r3.put("basicInfo", r4);
        HashMap r5 = new HashMap();
        r5.put("totalTime", Long.valueOf(this.f52343e));
        r5.put("dnsTime", Long.valueOf(this.f52344f));
        r5.put("connectionTime", Long.valueOf(this.f52345g));
        r5.put("requestTime", Long.valueOf(this.f52346h));
        r5.put("serverTime", Long.valueOf(this.f52347i));
        r5.put("responseTime", Long.valueOf(this.f52348j));
        r5.put("queueTime", Long.valueOf(this.f52349k));
        r5.put("parsingTime", Long.valueOf(this.f52350l));
        r3.put("timingInfo", r5);
        r3.put("connectionInfo", this.F);
        r3.put("threadPoolInfo", this.G);
        return r3;
    }

    public void k() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52343e = (System.nanoTime() - this.f52351m) / 1000000;
    }

    public void l() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52349k = (System.nanoTime() - this.f52351m) / 1000000;
    }

    public void m() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52351m = System.nanoTime();
    }

    public void n() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52361w = System.nanoTime();
    }

    public void o() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52360v = System.nanoTime();
    }

    public void p() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52359u = System.nanoTime();
    }

    public void q() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.A = System.nanoTime();
    }

    public void r() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52364z = System.nanoTime();
    }

    public void s() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        long r3 = System.nanoTime();
        this.f52363y = r3;
        this.f52347i = (r3 - this.f52362x) / 1000000;
    }

    public void t() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52357s = System.nanoTime();
    }

    public void u() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52356r = System.nanoTime();
    }

    public void b(long r5) {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52348j = (System.nanoTime() - this.f52363y) / 1000000;
        this.f52342d = r5;
    }

    public void a(boolean r3) {
        this.f52339a = r3;
        if (r3 == false) goto L6;
        this.f52340b++;
        return;
    }

    public void a(long r5) {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        this.f52346h = (System.nanoTime() - this.f52359u) / 1000000;
        this.f52341c = r5;
    }

    public void a() {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        k();
    }

    public void a(IOException r3) {
        if (this.f52339a == false) goto L5;
        return;
    L5:
        k();
    }

    public void a(String r6) {
        if (H == true) goto L10;
        return;
    L10:
        int r3 = m0.h();     // Catch: Exception -> L7
        int r4 = m0.x();     // Catch: Exception -> L7
        HashMap r5 = new HashMap();     // Catch: Exception -> L7
        r5.put("reason", r6);     // Catch: Exception -> L7
        r5.put(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));     // Catch: Exception -> L7
        r5.put("available_memory_mb", Integer.valueOf(r3));     // Catch: Exception -> L7
        r5.put("total_memory_mb", Integer.valueOf(r4));     // Catch: Exception -> L7
        j().put("task_rejection", r5);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        q0.b("NetworkRequestMonitor", "Failed to record task rejection: " + e.getMessage());
    }
}
