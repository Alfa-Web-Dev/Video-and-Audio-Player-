package com.bykv.vk.openvk.preload.a;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Class<? extends d> f25627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.a.b.a f25628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f25629c;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Class<? extends d> f25630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.bykv.vk.openvk.preload.a.b.a f25631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object[] f25632c;

        private a() {
        }

        static /* synthetic */ Class a(a r3) {
            return r3.f25630a;
        }

        static /* synthetic */ com.bykv.vk.openvk.preload.a.b.a b(a r3) {
            return r3.f25631b;
        }

        static /* synthetic */ Object[] c(a r3) {
            return r3.f25632c;
        }

        public static a a() {
            return new a();
        }

        public final h b() {
            return new h(this, 0);
        }

        public final a a(Class<? extends d> r3) {
            if (r3 == null) goto L6;
            this.f25630a = r3;
            return this;
        L6:
            throw new IllegalArgumentException("interceptor class == null");
        }

        public final a a(com.bykv.vk.openvk.preload.a.b.a r3) {
            this.f25631b = r3;
            return this;
        }

        public final a a(Object... r3) {
            this.f25632c = r3;
            return this;
        }
    }

    /* synthetic */ h(a r3, byte r4) {
        this(r3);
    }

    final com.bykv.vk.openvk.preload.a.b.a a() {
        return this.f25628b;
    }

    final Object[] b() {
        return this.f25629c;
    }

    private h(a r3) {
        this.f25627a = a.a(r3);
        this.f25628b = a.b(r3);
        this.f25629c = a.c(r3);
        if (this.f25627a == null) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Interceptor class == null");
    }
}
