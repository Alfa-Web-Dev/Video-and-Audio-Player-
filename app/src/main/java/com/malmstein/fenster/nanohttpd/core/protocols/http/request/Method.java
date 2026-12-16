package com.malmstein.fenster.nanohttpd.core.protocols.http.request;

import cz.msebera.android.httpclient.client.methods.HttpPatch;

/* JADX INFO: loaded from: classes5.dex */
public final enum Method extends Enum<Method> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Method f50673a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Method f50674b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Method f50675c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f50676d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f50677e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f50678f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Method f50679g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Method f50680h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Method f50681i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Method f50682j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Method f50683k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Method f50684l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Method f50685m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Method f50686n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Method f50687o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Method f50688p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ Method[] f50689q = null;

    static {
        f50673a = new Method("GET", 0);
        f50674b = new Method("PUT", 1);
        f50675c = new Method("POST", 2);
        f50676d = new Method("DELETE", 3);
        f50677e = new Method("HEAD", 4);
        f50678f = new Method("OPTIONS", 5);
        f50679g = new Method("TRACE", 6);
        f50680h = new Method("CONNECT", 7);
        f50681i = new Method(HttpPatch.METHOD_NAME, 8);
        f50682j = new Method("PROPFIND", 9);
        f50683k = new Method("PROPPATCH", 10);
        f50684l = new Method("MKCOL", 11);
        f50685m = new Method("MOVE", 12);
        f50686n = new Method("COPY", 13);
        f50687o = new Method("LOCK", 14);
        f50688p = new Method("UNLOCK", 15);
        f50689q = d();
    }

    private Method(String r3, int r4) {
        super(r3, r4);
    }

    private static /* synthetic */ Method[] d() {
        return new Method[]{f50673a, f50674b, f50675c, f50676d, f50677e, f50678f, f50679g, f50680h, f50681i, f50682j, f50683k, f50684l, f50685m, f50686n, f50687o, f50688p};
    }

    public static Method f(String r3) {
        if (r3 != null) goto L8;
        return null;
    L8:
        return valueOf(r3);
    L7:
        return null;
    }

    public static Method valueOf(String r3) {
        return (Method) Enum.valueOf(Method.class, r3);
    }

    public static Method[] values() {
        return (Method[]) f50689q.clone();
    }
}
