package com.bykv.vk.openvk.preload.geckox.a.a;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f25666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final c f25667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f25668c;

    /* JADX INFO: renamed from: com.bykv.vk.openvk.preload.geckox.a.a.a$a, reason: collision with other inner class name */
    public static final class C0029a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f25669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f25670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f25671c;

        public C0029a() {
            this.f25670b = b.f25672a;
        }

        static /* synthetic */ int a(C0029a r3) {
            return r3.f25669a;
        }

        static /* synthetic */ b b(C0029a r3) {
            return r3.f25670b;
        }

        static /* synthetic */ c c(C0029a r3) {
            return r3.f25671c;
        }

        public final C0029a a() {
            this.f25669a = 20;
            return this;
        }

        public final a b() {
            return new a(this, 0);
        }

        public final C0029a a(b r3) {
            if (r3 != null) goto L4;
            r3 = b.f25672a;
        L4:
            this.f25670b = r3;
            return this;
        }
    }

    /* synthetic */ a(C0029a r3, byte r4) {
        this(r3);
    }

    public final b a() {
        return this.f25668c;
    }

    private a(C0029a r3) {
        this.f25666a = C0029a.a(r3);
        this.f25668c = C0029a.b(r3);
        this.f25667b = C0029a.c(r3);
    }
}
