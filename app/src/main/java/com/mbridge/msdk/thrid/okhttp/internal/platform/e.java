package com.mbridge.msdk.thrid.okhttp.internal.platform;

import com.mbridge.msdk.thrid.okhttp.w;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
class e extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f56692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Method f56693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Method f56694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f56695f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f56696g;

    private static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f56697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f56698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f56699c;

        a(List<String> r3) {
            this.f56697a = r3;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object r6, Method r7, Object[] r8) throws Throwable {
            String r9 = r7.getName();
            Class<?> r3 = r7.getReturnType();
            if (r8 != null) goto L6;
            r8 = com.mbridge.msdk.thrid.okhttp.internal.c.f56359b;
        L6:
            if (r9.equals("supports") == false) goto L12;
            if (Boolean.TYPE != r3) goto L12;
            return Boolean.TRUE;
        L12:
            if (r9.equals("unsupported") == false) goto L18;
            if (Void.TYPE != r3) goto L18;
            this.f56698b = true;
            return null;
        L18:
            if (r9.equals("protocols") == false) goto L24;
            if (r8.length != 0) goto L24;
            return this.f56697a;
        L24:
            if (r9.equals("selectProtocol") == true) goto L28;
            if (r9.equals("select") == true) goto L28;
        L43:
            if (r9.equals("protocolSelected") == true) goto L47;
            if (r9.equals("selected") == true) goto L47;
        L51:
            return r7.invoke(this, r8);
        L47:
            if (r8.length != 1) goto L51;
            this.f56699c = (String) r8[0];
            return null;
        L28:
            if (String.class != r3) goto L43;
            if (r8.length != 1) goto L43;
            Object r4 = r8[0];
            if ((r4 instanceof List) == false) goto L43;
            List r5 = (List) r4;
            int r10 = r5.size();
            int r11 = 0;
        L34:
            if (r11 >= r10) goto L40;
            if (this.f56697a.contains(r5.get(r11)) == true) goto L37;
            r11 = r11 + 1;
            goto L34
        L37:
            String r12 = (String) r5.get(r11);
            this.f56699c = r12;
            return r12;
        L40:
            String r13 = this.f56697a.get(0);
            this.f56699c = r13;
            return r13;
        }
    }

    e(Method r3, Method r4, Method r5, Class<?> r6, Class<?> r7) {
        this.f56692c = r3;
        this.f56693d = r4;
        this.f56694e = r5;
        this.f56695f = r6;
        this.f56696g = r7;
    }

    public static g h() {
        Class<?> r3 = Class.forName("org.eclipse.jetty.alpn.ALPN");     // Catch: Throwable -> L5
        Class<?> r4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");     // Catch: Throwable -> L5
        return new e(r3.getMethod("put", new Class[]{SSLSocket.class, r4}), r3.getMethod("get", new Class[]{SSLSocket.class}), r3.getMethod("remove", new Class[]{SSLSocket.class}), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
    L5:
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(SSLSocket r3, String r4, List<w> r5) {
        List<String> r6 = g.a(r5);
        Object r7 = Proxy.newProxyInstance(g.class.getClassLoader(), new Class[]{this.f56695f, this.f56696g}, new a(r6));     // Catch: Throwable -> L5 InvocationTargetException -> L7
        this.f56692c.invoke(null, new Object[]{r3, r7});     // Catch: Throwable -> L5 InvocationTargetException -> L7
        return;
    L5:
        e = move-exception;
        throw com.mbridge.msdk.thrid.okhttp.internal.c.a("unable to set alpn", e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @Nullable
    public String b(SSLSocket r4) {
        a r5 = (a) Proxy.getInvocationHandler(this.f56693d.invoke(null, new Object[]{r4}));     // Catch: IllegalAccessException -> L8 InvocationTargetException -> L10
        boolean r3 = r5.f56698b;     // Catch: IllegalAccessException -> L8 InvocationTargetException -> L10
        if (r3 == false) goto L5;
    L12:
        if (r3 == false) goto L15;
        return null;
    L15:
        return r5.f56699c;
    L5:
        if (r5.f56699c != null) goto L12;
        g.d().a(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);     // Catch: IllegalAccessException -> L8 InvocationTargetException -> L10
        return null;
    L8:
        e = e;
    L17:
        throw com.mbridge.msdk.thrid.okhttp.internal.c.a("unable to get selected protocol", e);
    L10:
        e = e;
        goto L17
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(SSLSocket r3) {
        this.f56694e.invoke(null, new Object[]{r3});     // Catch: Throwable -> L4 IllegalAccessException -> L6
        return;
    L4:
        e = move-exception;
        throw com.mbridge.msdk.thrid.okhttp.internal.c.a("unable to remove alpn", e);
    }
}
