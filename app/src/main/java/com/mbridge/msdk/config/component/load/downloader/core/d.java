package com.mbridge.msdk.config.component.load.downloader.core;

import android.text.TextUtils;
import com.mbridge.msdk.config.component.load.downloader.DownloadProgress;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes5.dex */
public class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f52107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.b<T> f52108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.c f52109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f52110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f52111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Future f52112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private HashMap<String, List<String>> f52113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile com.mbridge.msdk.config.component.load.downloader.h f52114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f52115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f52116j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile int f52117k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f52118l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private com.mbridge.msdk.config.component.load.downloader.e f52119m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f52120n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f52121o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f52122p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f52123q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f52124r;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f52125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f52126b;

        a(d r3, com.mbridge.msdk.config.component.load.downloader.b r4) {
            this.f52126b = r3;
            this.f52125a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
        L5:
            e = move-exception;
            q0.b("DownloadRequest", e.getMessage());
            return;
        L3:
            if (d.a(this.f52126b) == null) goto L7;
            d.a(this.f52126b).a(this.f52125a);     // Catch: Exception -> L5
        L7:
            d.b(this.f52126b);     // Catch: Exception -> L5
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f52127a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.a f52128b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f52129c;

        b(d r3, com.mbridge.msdk.config.component.load.downloader.b r4, com.mbridge.msdk.config.component.load.downloader.a r5) {
            this.f52129c = r3;
            this.f52127a = r4;
            this.f52128b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
        L6:
            e = move-exception;
            q0.b("DownloadRequest", e.getMessage());
            return;
        L3:
            if (d.c(this.f52129c) >= d.d(this.f52129c)) goto L8;
            this.f52129c.a(com.mbridge.msdk.config.component.load.downloader.e.f52233h);     // Catch: Exception -> L6
            d r3 = this.f52129c;     // Catch: Exception -> L6
            d.a(r3, d.c(r3) + 1);     // Catch: Exception -> L6
            this.f52129c.a(0);     // Catch: Exception -> L6
            this.f52129c.b(0);     // Catch: Exception -> L6
            com.mbridge.msdk.config.component.load.downloader.core.f.a().b(this.f52129c);     // Catch: Exception -> L6
            com.mbridge.msdk.config.component.load.downloader.core.f.a().a(this.f52129c);     // Catch: Exception -> L6
            return;
        L8:
            this.f52129c.a(com.mbridge.msdk.config.component.load.downloader.e.f52231f);     // Catch: Exception -> L6
            if (d.a(this.f52129c) == null) goto L11;
            d.a(this.f52129c).a(this.f52127a, this.f52128b);     // Catch: Exception -> L6
        L11:
            d.b(this.f52129c);     // Catch: Exception -> L6
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f52130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DownloadProgress f52131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f52132c;

        c(d r3, com.mbridge.msdk.config.component.load.downloader.b r4, DownloadProgress r5) {
            this.f52132c = r3;
            this.f52130a = r4;
            this.f52131b = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
        L6:
            e = move-exception;
            q0.b("DownloadRequest", e.getMessage());
            return;
        L3:
            if (d.a(this.f52132c) == null) goto L8;
            d.a(this.f52132c).a(this.f52130a, this.f52131b);     // Catch: Exception -> L6
            return;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.config.component.load.downloader.core.d$d, reason: collision with other inner class name */
    class RunnableC0237d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f52133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f52134b;

        RunnableC0237d(d r3, com.mbridge.msdk.config.component.load.downloader.b r4) {
            this.f52134b = r3;
            this.f52133a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
        L6:
            e = move-exception;
            q0.b("DownloadRequest", e.getMessage());
            return;
        L3:
            if (d.a(this.f52134b) == null) goto L8;
            d.a(this.f52134b).c(this.f52133a);     // Catch: Exception -> L6
            return;
        }
    }

    class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f52135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f52136b;

        e(d r3, com.mbridge.msdk.config.component.load.downloader.b r4) {
            this.f52136b = r3;
            this.f52135a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
        L6:
            e = move-exception;
            q0.b("DownloadRequest", e.getMessage());
            return;
        L3:
            if (d.a(this.f52136b) == null) goto L8;
            d.a(this.f52136b).b(this.f52135a);     // Catch: Exception -> L6
            return;
        }
    }

    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.config.component.load.downloader.b f52137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f52138b;

        f(d r3, com.mbridge.msdk.config.component.load.downloader.b r4) {
            this.f52138b = r3;
            this.f52137a = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
        L10:
            e = move-exception;
            q0.b("DownloadRequest", e.getMessage());
            return;
        L4:
            if (d.e(this.f52138b) == null) goto L13;
            if (d.e(this.f52138b).isEmpty() == true) goto L13;
            String r3 = (String) d.e(this.f52138b).get("responseHeaders");     // Catch: Exception -> L10
            if (TextUtils.isEmpty(r3) == true) goto L13;
            this.f52137a.a("responseHeaders", r3);     // Catch: Exception -> L10
        L13:
            if (d.a(this.f52138b) == null) goto L15;
            d.a(this.f52138b).d(this.f52137a);     // Catch: Exception -> L10
        L15:
            d.b(this.f52138b);     // Catch: Exception -> L10
        }
    }

    d(com.mbridge.msdk.config.component.load.downloader.core.e<T> r3) {
        this.f52117k = 0;
        this.f52121o = 0;
        this.f52113g = r3.f52144f;
        this.f52109c = r3.f52141c;
        this.f52115i = r3.f52145g;
        this.f52107a = r3.f52139a;
        this.f52122p = r3.f52148j;
        this.f52108b = r3.f52140b;
        this.f52124r = r3.f52149k;
        this.f52114h = r3.f52142d;
        this.f52116j = r3.f52146h;
        this.f52120n = r3.f52147i;
        this.f52111e = r3.f52143e;
    }

    static /* synthetic */ com.mbridge.msdk.config.component.load.downloader.h a(d r3) {
        return r3.f52114h;
    }

    static /* synthetic */ void b(d r3) {
        r3.b();
    }

    static /* synthetic */ int c(d r3) {
        return r3.f52117k;
    }

    static /* synthetic */ int d(d r3) {
        return r3.f52116j;
    }

    static /* synthetic */ Map e(d r3) {
        return r3.f52111e;
    }

    public String f() {
        com.mbridge.msdk.config.component.load.downloader.b<T> r3 = this.f52108b;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.d();
    }

    public long g() {
        return this.f52110d;
    }

    public long h() {
        return this.f52115i;
    }

    public int i() {
        return this.f52118l;
    }

    public com.mbridge.msdk.config.component.load.downloader.e j() {
        return this.f52119m;
    }

    public long k() {
        return this.f52120n;
    }

    public long l() {
        return this.f52121o;
    }

    public long m() {
        return this.f52124r;
    }

    public void n() {
        com.mbridge.msdk.config.component.load.downloader.core.f.a().a(this);
    }

    static /* synthetic */ int a(d r3, int r4) {
        r3.f52117k = r4;
        return r4;
    }

    public void b(long r3) {
        this.f52121o = r3;
    }

    public long c() {
        return this.f52107a;
    }

    public com.mbridge.msdk.config.component.load.downloader.b<T> d() {
        return this.f52108b;
    }

    public com.mbridge.msdk.config.component.load.downloader.c e() {
        return this.f52109c;
    }

    public static d a(com.mbridge.msdk.config.component.load.downloader.core.e r3) {
        return new d(r3);
    }

    public void b(com.mbridge.msdk.config.component.load.downloader.b<T> r3) {
        i.b().a().getDownloadResultTasks().execute(new a(this, r3));
    }

    public void c(com.mbridge.msdk.config.component.load.downloader.b<T> r3) {
        if (this.f52119m == com.mbridge.msdk.config.component.load.downloader.e.f52230e) goto L6;
        i.b().a().getDownloadResultTasks().execute(new e(this, r3));
        return;
    }

    public void d(com.mbridge.msdk.config.component.load.downloader.b<T> r3) {
        if (this.f52119m == com.mbridge.msdk.config.component.load.downloader.e.f52230e) goto L6;
        i.b().a().getDownloadResultTasks().execute(new RunnableC0237d(this, r3));
        return;
    }

    public void e(com.mbridge.msdk.config.component.load.downloader.b<T> r3) {
        if (this.f52119m == com.mbridge.msdk.config.component.load.downloader.e.f52230e) goto L6;
        a(com.mbridge.msdk.config.component.load.downloader.e.f52229d);
        i.b().a().getDownloadResultTasks().execute(new f(this, r3));
        return;
    }

    private void b() {
        a();
        com.mbridge.msdk.config.component.load.downloader.core.f.a().b(this);
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b<T> r3) {
        this.f52119m = com.mbridge.msdk.config.component.load.downloader.e.f52230e;
        Future r4 = this.f52112f;
        if (r4 == null) goto L6;
        r4.cancel(false);
        return;
    }

    public String a(String r3, String r4) {
        if (com.mbridge.msdk.config.component.load.downloader.utils.a.b(this.f52111e) == false) goto L5;
    L13:
        return r4;
    L5:
        if (this.f52111e.containsKey(r3) == false) goto L13;
        if (TextUtils.isEmpty(r3) == true) goto L13;
        String r5 = this.f52111e.get(r3);
        if (TextUtils.isEmpty(r5) == true) goto L13;
        return r5;
    }

    public void a(long r3) {
        this.f52110d = r3;
    }

    public void a(int r3) {
        this.f52118l = r3;
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.e r3) {
        this.f52119m = r3;
    }

    public void a(String r3) {
        this.f52123q = r3;
    }

    private void a() {
        this.f52114h = null;
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b<T> r3, com.mbridge.msdk.config.component.load.downloader.a r4) {
        if (this.f52119m == com.mbridge.msdk.config.component.load.downloader.e.f52230e) goto L6;
        a(com.mbridge.msdk.config.component.load.downloader.e.f52231f);
        i.b().a().getDownloadResultTasks().execute(new b(this, r3, r4));
        return;
    }

    public void a(com.mbridge.msdk.config.component.load.downloader.b<T> r3, DownloadProgress r4) {
        if (this.f52119m == com.mbridge.msdk.config.component.load.downloader.e.f52230e) goto L6;
        i.b().a().getDownloadResultTasks().execute(new c(this, r3, r4));
        return;
    }

    public void a(Future r3) {
        this.f52112f = r3;
    }
}
