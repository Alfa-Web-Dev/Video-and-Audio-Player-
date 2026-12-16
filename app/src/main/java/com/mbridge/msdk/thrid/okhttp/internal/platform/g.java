package com.mbridge.msdk.thrid.okhttp.internal.platform;

import com.mbridge.msdk.thrid.okhttp.v;
import com.mbridge.msdk.thrid.okhttp.w;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f56703a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f56704b = null;

    static {
        f56703a = c();
        f56704b = Logger.getLogger(v.class.getName());
    }

    public g() {
    }

    private static g c() {
        if (f() == false) goto L7;
        return a();
    L7:
        return b();
    }

    public static g d() {
        return f56703a;
    }

    public static boolean f() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean g() {
        if ("conscrypt".equals(System.getProperty("okhttp.platform")) == false) goto L7;
        return true;
    L7:
        return "Conscrypt".equals(Security.getProviders()[0].getName());
    }

    public void a(SSLSocket r3) {
    }

    @Nullable
    public String b(SSLSocket r3) {
        return null;
    }

    public SSLContext e() {
        if ("1.7".equals(System.getProperty("java.specification.version")) == false) goto L14;
        return SSLContext.getInstance("TLSv1.2");
    L14:
        return SSLContext.getInstance("TLS");
    L8:
        e = move-exception;
        throw new IllegalStateException("No TLS provider", e);
    }

    public String toString() {
        return getClass().getSimpleName();
    }

    public void a(SSLSocket r3, @Nullable String r4, List<w> r5) throws IOException {
    }

    public boolean b(String r3) {
        return true;
    }

    private static g b() {
        if (g() == false) goto L7;
        c r3 = c.h();
        if (r3 == null) goto L7;
        return r3;
    L7:
        d r4 = d.h();
        if (r4 == null) goto L10;
        return r4;
    L10:
        g r5 = e.h();
        if (r5 == null) goto L14;
        return r5;
    L14:
        return new g();
    }

    public void a(SSLSocketFactory r3) {
    }

    public void a(Socket r3, InetSocketAddress r4, int r5) throws IOException {
        r3.connect(r4, r5);
    }

    public void a(int r3, String r4, @Nullable Throwable r5) {
        if (r3 != 5) goto L5;
        Level r6 = Level.WARNING;
    L6:
        f56704b.log(r6, r4, r5);
        return;
    L5:
        r6 = Level.INFO;
        goto L6
    }

    public Object a(String r3) {
        if (f56704b.isLoggable(Level.FINE) == true) goto L5;
        return null;
    L5:
        return new Throwable(r3);
    }

    static byte[] b(List<w> r5) {
        com.mbridge.msdk.thrid.okio.c r3 = new com.mbridge.msdk.thrid.okio.c();
        int r4 = r5.size();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L10;
        w r7 = r5.get(r6);
        if (r7 == w.f56842b) goto L8;
        r3.c(r7.toString().length());
        r3.b(r7.toString());
    L8:
        r6 = r6 + 1;
        goto L3
    L10:
        return r3.n();
    }

    public void a(String r3, Object r4) {
        if (r4 != null) goto L4;
        r3 = r3 + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
    L4:
        a(5, r3, (Throwable) r4);
    }

    public static List<String> a(List<w> r5) {
        ArrayList r3 = new ArrayList(r5.size());
        int r4 = r5.size();
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        w r7 = r5.get(r6);
        if (r7 == w.f56842b) goto L8;
        r3.add(r7.toString());
    L8:
        r6 = r6 + 1;
        goto L3
    L9:
        return r3;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.tls.e b(X509TrustManager r3) {
        return new com.mbridge.msdk.thrid.okhttp.internal.tls.b(r3.getAcceptedIssuers());
    }

    public com.mbridge.msdk.thrid.okhttp.internal.tls.c a(X509TrustManager r3) {
        return new com.mbridge.msdk.thrid.okhttp.internal.tls.a(b(r3));
    }

    private static g a() {
        g r3 = a.h();
        if (r3 == null) goto L5;
        return r3;
    L5:
        g r4 = b.h();
        if (r4 == null) goto L9;
        return r4;
    L9:
        throw new NullPointerException("No platform found on Android");
    }
}
