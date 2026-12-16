package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static IThreadPoolCallback f25680r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static ThreadPoolExecutor f25681s;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.c f25683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IStatisticMonitor f25684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final INetWork f25685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f25686e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f25687f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.bykv.vk.openvk.preload.geckox.a.a.a f25688g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Long f25689h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f25690i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f25691j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f25692k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f25693l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f25694m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final File f25695n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f25696o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f25697p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private JSONObject f25698q;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private INetWork f25699a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<String> f25700b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private List<String> f25701c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f25702d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.geckox.a.a.c f25703e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private IStatisticMonitor f25704f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f25705g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.geckox.a.a.a f25706h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Long f25707i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f25708j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private String f25709k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private String f25710l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private File f25711m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private String f25712n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f25713o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f25714p;

        public a(Context r3) {
            this.f25705g = true;
            this.f25702d = r3.getApplicationContext();
        }

        static /* synthetic */ Context a(a r3) {
            return r3.f25702d;
        }

        static /* synthetic */ List b(a r3) {
            return r3.f25700b;
        }

        static /* synthetic */ List c(a r3) {
            return r3.f25701c;
        }

        static /* synthetic */ com.bykv.vk.openvk.preload.geckox.a.a.c d(a r3) {
            return r3.f25703e;
        }

        static /* synthetic */ com.bykv.vk.openvk.preload.geckox.a.a.a e(a r3) {
            return r3.f25706h;
        }

        static /* synthetic */ Long f(a r3) {
            return r3.f25707i;
        }

        static /* synthetic */ String g(a r3) {
            return r3.f25708j;
        }

        static /* synthetic */ String h(a r3) {
            return r3.f25709k;
        }

        static /* synthetic */ String i(a r3) {
            return r3.f25712n;
        }

        static /* synthetic */ String j(a r3) {
            return r3.f25713o;
        }

        static /* synthetic */ long k(a r3) {
            return r3.f25714p;
        }

        static /* synthetic */ File l(a r3) {
            return r3.f25711m;
        }

        static /* synthetic */ String m(a r3) {
            return r3.f25710l;
        }

        static /* synthetic */ INetWork n(a r3) {
            return r3.f25699a;
        }

        static /* synthetic */ IStatisticMonitor o(a r3) {
            return r3.f25704f;
        }

        static /* synthetic */ boolean p(a r3) {
            return r3.f25705g;
        }

        public final a a(String... r3) {
            this.f25701c = Arrays.asList(r3);
            return this;
        }

        public final a b(String... r3) {
            this.f25700b = Arrays.asList(r3);
            return this;
        }

        public final a c(String r3) {
            this.f25710l = r3;
            return this;
        }

        public final a a(INetWork r3) {
            this.f25699a = r3;
            return this;
        }

        public final a b() {
            this.f25707i = 38L;
            return this;
        }

        public final a a(long r3) {
            this.f25714p = r3;
            return this;
        }

        public final a b(String r3) {
            this.f25709k = r3;
            return this;
        }

        public final a a(IStatisticMonitor r3) {
            this.f25704f = r3;
            return this;
        }

        public final a a() {
            this.f25705g = false;
            return this;
        }

        public final a a(com.bykv.vk.openvk.preload.geckox.a.a.a r3) {
            this.f25706h = r3;
            return this;
        }

        public final a a(String r3) {
            this.f25708j = r3;
            return this;
        }

        public final a a(File r3) {
            this.f25711m = r3;
            return this;
        }
    }

    /* synthetic */ b(a r3, byte r4) {
        this(r3);
    }

    public static Executor g() {
        return t();
    }

    public static Executor h() {
        return t();
    }

    public static ExecutorService t() {
        IThreadPoolCallback r3 = f25680r;
        if (r3 == null) goto L5;
        ExecutorService r4 = r3.getThreadPool();
    L6:
        if (r4 == null) goto L9;
        return r4;
    L9:
        if (f25681s != null) goto L22;
        monitor-enter(b.class);
    L15:
        th = move-exception;
        throw th;
    L13:
        if (f25681s != null) goto L17;
        ThreadPoolExecutor r5 = new ThreadPoolExecutor(2, 2, 20, TimeUnit.SECONDS, new LinkedBlockingQueue());     // Catch: Throwable -> L15
        f25681s = r5;     // Catch: Throwable -> L15
        r5.allowCoreThreadTimeOut(true);     // Catch: Throwable -> L15
    L17:
        monitor-exit(b.class);     // Catch: Throwable -> L15
    L22:
        return f25681s;
    L5:
        r4 = null;
        goto L6
    }

    public final Context a() {
        return this.f25682a;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.a b() {
        return this.f25688g;
    }

    public final boolean c() {
        return this.f25696o;
    }

    public final List<String> d() {
        return this.f25687f;
    }

    public final List<String> e() {
        return this.f25686e;
    }

    public final JSONObject f() {
        return this.f25698q;
    }

    public final INetWork i() {
        return this.f25685d;
    }

    public final String j() {
        return this.f25692k;
    }

    public final long k() {
        return this.f25689h.longValue();
    }

    public final String l() {
        return this.f25694m;
    }

    public final String m() {
        return this.f25693l;
    }

    public final File n() {
        return this.f25695n;
    }

    public final String o() {
        return this.f25690i;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.c p() {
        return this.f25683b;
    }

    public final IStatisticMonitor q() {
        return this.f25684c;
    }

    public final String r() {
        return this.f25691j;
    }

    public final long s() {
        return this.f25697p;
    }

    private b(a r7) {
        Context r3 = a.a(r7);
        this.f25682a = r3;
        if (r3 == null) goto L31;
        List<String> r4 = a.b(r7);
        this.f25686e = r4;
        this.f25687f = a.c(r7);
        this.f25683b = a.d(r7);
        this.f25688g = a.e(r7);
        Long r5 = a.f(r7);
        this.f25689h = r5;
        if (TextUtils.isEmpty(a.g(r7)) == false) goto L7;
        this.f25690i = com.bykv.vk.openvk.preload.geckox.utils.a.a(r3);
    L8:
        String r6 = a.h(r7);
        this.f25691j = r6;
        this.f25693l = a.i(r7);
        this.f25694m = a.j(r7);
        this.f25697p = a.k(r7);
        if (a.l(r7) != null) goto L11;
        this.f25695n = new File(r3.getFilesDir(), "gecko_offline_res_x");
    L12:
        String r8 = a.m(r7);
        this.f25692k = r8;
        if (TextUtils.isEmpty(r8) == true) goto L29;
        if (r4 == null) goto L27;
        if (r4.isEmpty() == true) goto L27;
        if (r5 == null) goto L25;
        if (TextUtils.isEmpty(r6) == true) goto L23;
        this.f25685d = a.n(r7);
        this.f25684c = a.o(r7);
        this.f25696o = a.p(r7);
        return;
    L23:
        throw new IllegalArgumentException("deviceId key empty");
    L25:
        throw new IllegalArgumentException("appId == null");
    L27:
        throw new IllegalArgumentException("access key empty");
    L29:
        throw new IllegalArgumentException("host == null");
    L11:
        this.f25695n = a.l(r7);
        goto L12
    L7:
        this.f25690i = a.g(r7);
        goto L8
    L31:
        throw new IllegalArgumentException("context == null");
    }

    public final void a(JSONObject r3) {
        this.f25698q = r3;
    }

    public static void a(IThreadPoolCallback r3) {
        f25680r = r3;
    }
}
