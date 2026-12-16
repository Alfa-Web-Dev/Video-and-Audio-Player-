package com.mbridge.msdk.config.component.load.downloader;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f52236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f52237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f52238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f52239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f52240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f52241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f52242g;

    static /* synthetic */ class a {
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f52243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f52244b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f52245c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f52246d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f52247e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f52248f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f52249g;

        public b() {
            this(null);
        }

        static /* synthetic */ long a(b r3) {
            return r3.f52243a;
        }

        static /* synthetic */ long b(b r3) {
            return r3.f52245c;
        }

        static /* synthetic */ long c(b r3) {
            return r3.f52246d;
        }

        static /* synthetic */ int d(b r3) {
            return r3.f52247e;
        }

        static /* synthetic */ int e(b r3) {
            return r3.f52248f;
        }

        static /* synthetic */ long f(b r3) {
            return r3.f52244b;
        }

        static /* synthetic */ int g(b r3) {
            return r3.f52249g;
        }

        public b(f r5) {
            this.f52243a = 20000;
            this.f52244b = 10;
            this.f52245c = 20000;
            this.f52246d = 20000;
            this.f52247e = 64;
            this.f52248f = 20;
            this.f52249g = 10;
            if (com.mbridge.msdk.config.component.load.downloader.utils.a.a(r5) == false) goto L6;
            this.f52245c = r5.c();
            this.f52243a = r5.a();
            this.f52247e = r5.f();
            this.f52246d = r5.d();
            this.f52248f = r5.g();
            this.f52244b = r5.b();
            this.f52249g = r5.e();
            return;
        }

        public f a() {
            return new f(this, null);
        }

        public b a(int r3) {
            this.f52249g = r3;
            return this;
        }
    }

    /* synthetic */ f(b r3, a r4) {
        this(r3);
    }

    public long a() {
        return this.f52236a;
    }

    public long b() {
        return this.f52237b;
    }

    public long c() {
        return this.f52238c;
    }

    public long d() {
        return this.f52239d;
    }

    public int e() {
        return this.f52242g;
    }

    public int f() {
        return this.f52240e;
    }

    public int g() {
        return this.f52241f;
    }

    private f(b r3) {
        this.f52236a = b.a(r3);
        this.f52238c = b.b(r3);
        this.f52239d = b.c(r3);
        this.f52240e = b.d(r3);
        this.f52241f = b.e(r3);
        this.f52237b = b.f(r3);
        this.f52242g = b.g(r3);
    }
}
