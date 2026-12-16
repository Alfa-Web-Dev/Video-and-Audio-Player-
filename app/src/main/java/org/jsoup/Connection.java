package org.jsoup;

import cz.msebera.android.httpclient.client.methods.HttpPatch;

/* JADX INFO: loaded from: classes6.dex */
public interface Connection {

    public interface Base<T extends Base> {
    }

    public interface KeyVal {
    }

    public static final enum Method extends Enum<Method> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Method f98963b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Method f98964c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Method f98965d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Method f98966e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final Method f98967f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final Method f98968g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final Method f98969h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final Method f98970i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final /* synthetic */ Method[] f98971j = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f98972a;

        static {
            Method r3 = new Method("GET", 0, false);
            f98963b = r3;
            Method r4 = new Method("POST", 1, true);
            f98964c = r4;
            Method r5 = new Method("PUT", 2, true);
            f98965d = r5;
            Method r6 = new Method("DELETE", 3, false);
            f98966e = r6;
            Method r7 = new Method(HttpPatch.METHOD_NAME, 4, true);
            f98967f = r7;
            Method r8 = new Method("HEAD", 5, false);
            f98968g = r8;
            Method r9 = new Method("OPTIONS", 6, false);
            f98969h = r9;
            Method r10 = new Method("TRACE", 7, false);
            f98970i = r10;
            f98971j = new Method[]{r3, r4, r5, r6, r7, r8, r9, r10};
        }

        private Method(String r3, int r4, boolean r5) {
            super(r3, r4);
            this.f98972a = r5;
        }

        public static Method valueOf(String r3) {
            return (Method) Enum.valueOf(Method.class, r3);
        }

        public static Method[] values() {
            return (Method[]) f98971j.clone();
        }
    }

    public interface Request extends Base<Request> {
    }

    public interface Response extends Base<Response> {
    }
}
