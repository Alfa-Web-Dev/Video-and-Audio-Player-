package com.mbridge.msdk.thrid.okhttp.internal.platform;

import android.os.Build;
import android.util.Log;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.mbridge.msdk.thrid.okhttp.w;
import com.unity3d.services.core.fid.Constants;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes5.dex */
class b extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class<?> f56677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f<Socket> f56678d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f<Socket> f56679e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f<Socket> f56680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f<Socket> f56681g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f56682h;

    static final class a extends com.mbridge.msdk.thrid.okhttp.internal.tls.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f56683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f56684b;

        a(Object r3, Method r4) {
            this.f56683a = r3;
            this.f56684b = r4;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.tls.c
        public List<Certificate> a(List<Certificate> r4, String r5) throws SSLPeerUnverifiedException {
            X509Certificate[] r6 = (X509Certificate[]) r4.toArray(new X509Certificate[r4.size()]);     // Catch: IllegalAccessException -> L4 InvocationTargetException -> L6
            return (List) this.f56684b.invoke(this.f56683a, new Object[]{r6, "RSA", r5});
        L4:
            e = move-exception;
            throw new AssertionError(e);
        L6:
            e = move-exception;
            SSLPeerUnverifiedException r7 = new SSLPeerUnverifiedException(e.getMessage());
            r7.initCause(e);
            throw r7;
        }

        public boolean equals(Object r3) {
            return r3 instanceof a;
        }

        public int hashCode() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.thrid.okhttp.internal.platform.b$b, reason: collision with other inner class name */
    static final class C0320b implements com.mbridge.msdk.thrid.okhttp.internal.tls.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f56685a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f56686b;

        C0320b(X509TrustManager r3, Method r4) {
            this.f56686b = r4;
            this.f56685a = r3;
        }

        @Override // com.mbridge.msdk.thrid.okhttp.internal.tls.e
        public X509Certificate a(X509Certificate r4) {
            TrustAnchor r5 = (TrustAnchor) this.f56686b.invoke(this.f56685a, new Object[]{r4});     // Catch: IllegalAccessException -> L7 InvocationTargetException -> L12
            if (r5 == null) goto L9;
            return r5.getTrustedCert();
        L7:
            e = move-exception;
            throw com.mbridge.msdk.thrid.okhttp.internal.c.a("unable to get issues and signature", e);
        L9:
            return null;
        }

        public boolean equals(Object r5) {
            if (r5 != this) goto L6;
            return true;
        L6:
            if ((r5 instanceof C0320b) == true) goto L8;
            return false;
        L8:
            C0320b r6 = (C0320b) r5;
            if (this.f56685a.equals(r6.f56685a) == true) goto L11;
        L13:
            return false;
        L11:
            if (this.f56686b.equals(r6.f56686b) == false) goto L13;
            return true;
        }

        public int hashCode() {
            return this.f56685a.hashCode() + (this.f56686b.hashCode() * 31);
        }
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f56687a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f56688b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f56689c;

        c(Method r3, Method r4, Method r5) {
            this.f56687a = r3;
            this.f56688b = r4;
            this.f56689c = r5;
        }

        Object a(String r4) {
            Method r3 = this.f56687a;
            if (r3 != null) goto L8;
        L6:
            return null;
        L8:
            Object r5 = r3.invoke(null, null);     // Catch: Exception -> L7
            this.f56688b.invoke(r5, new Object[]{r4});     // Catch: Exception -> L7
            return r5;
        }

        boolean a(Object r3) {
            if (r3 != null) goto L9;
            return false;
        L9:
            this.f56689c.invoke(r3, null);     // Catch: Exception -> L8
            return true;
        L11:
            return false;
        }

        static c a() {
            Method r3 = null;
            Class<?> r4 = Class.forName("dalvik.system.CloseGuard");     // Catch: Exception -> L5
            Method r5 = r4.getMethod("get", null);     // Catch: Exception -> L5
            Method r6 = r4.getMethod(TtmlNode.TEXT_EMPHASIS_MARK_OPEN, new Class[]{String.class});     // Catch: Exception -> L5
            Method r7 = r4.getMethod("warnIfOpen", null);     // Catch: Exception -> L5
            r3 = r5;
        L7:
            return new c(r3, r6, r7);
        L5:
            r7 = null;
            r6 = null;
            goto L7
        }
    }

    b(Class<?> r3, f<Socket> r4, f<Socket> r5, f<Socket> r6, f<Socket> r7) {
        this.f56682h = c.a();
        this.f56677c = r3;
        this.f56678d = r4;
        this.f56679e = r5;
        this.f56680f = r6;
        this.f56681g = r7;
    }

    public static g h() {
        if (g.f() == true) goto L17;
        return null;
    L17:
        Class<?> r3 = Class.forName("com.android.org.conscrypt.SSLParametersImpl");     // Catch: ClassNotFoundException -> L7
    L6:
        Class<?> r4 = r3;
        f r5 = new f(null, "setUseSessionTickets", new Class[]{Boolean.TYPE});     // Catch: ClassNotFoundException -> L14
        f r6 = new f(null, "setHostname", new Class[]{String.class});     // Catch: ClassNotFoundException -> L14
        if (j() == false) goto L11;
        f r7 = new f(byte[].class, "getAlpnSelectedProtocol", new Class[0]);     // Catch: ClassNotFoundException -> L14
        f r8 = new f(null, "setAlpnProtocols", new Class[]{byte[].class});     // Catch: ClassNotFoundException -> L14
    L12:
        return new b(r4, r5, r6, r7, r8);
    L11:
        r7 = null;
        r8 = null;
        goto L12
    L7:
        r3 = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");     // Catch: ClassNotFoundException -> L14
    L14:
        return null;
    }

    static int i() {
        return Build.VERSION.SDK_INT;
    L4:
        return 0;
    }

    private static boolean j() {
        if (Security.getProvider("GMSCore_OpenSSL") == null) goto L9;
        return true;
    L9:
        Class.forName("android.net.Network");     // Catch: ClassNotFoundException -> L7
        return true;
    L7:
        return false;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(Socket r3, InetSocketAddress r4, int r5) throws IOException {
        r3.connect(r4, r5);     // Catch: ClassCastException -> L5 SecurityException -> L11 AssertionError -> L14
        return;
    L14:
        e = move-exception;
        if (com.mbridge.msdk.thrid.okhttp.internal.c.a(e) == true) goto L18;
        throw e;
    L18:
        throw new IOException(e);
    L5:
        e = move-exception;
        if (Build.VERSION.SDK_INT != 26) goto L10;
        IOException r6 = new IOException("Exception in connect");
        r6.initCause(e);
        throw r6;
    L10:
        throw e;
    L11:
        e = move-exception;
        IOException r7 = new IOException("Exception in connect");
        r7.initCause(e);
        throw r7;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @Nullable
    public String b(SSLSocket r4) {
        f<Socket> r3 = this.f56680f;
        if (r3 != null) goto L6;
        return null;
    L6:
        if (r3.a(r4) == true) goto L8;
        return null;
    L8:
        byte[] r5 = (byte[]) this.f56680f.d(r4, new Object[0]);
        if (r5 != null) goto L11;
        return null;
    L11:
        return new String(r5, com.mbridge.msdk.thrid.okhttp.internal.c.f56367j);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public SSLContext e() {
        return SSLContext.getInstance("TLS");
    L4:
        e = move-exception;
        throw new IllegalStateException("No TLS provider", e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public boolean b(String r4) {
        Class<?> r3 = Class.forName("android.security.NetworkSecurityPolicy");     // Catch: InvocationTargetException -> L4 IllegalArgumentException -> L6 IllegalAccessException -> L8 Throwable -> L11
        return b(r4, r3, r3.getMethod(Constants.GET_INSTANCE, null).invoke(null, null));
    L8:
        e = e;
    L10:
        throw com.mbridge.msdk.thrid.okhttp.internal.c.a("unable to determine cleartext support", e);
    L6:
        e = e;
    L4:
        e = e;
    L12:
        return super.b(r4);
    }

    private boolean b(String r3, Class<?> r4, Object r5) throws InvocationTargetException, IllegalAccessException {
        return ((Boolean) r4.getMethod("isCleartextTrafficPermitted", new Class[]{String.class}).invoke(r5, new Object[]{r3})).booleanValue();
    L5:
        return a(r3, r4, r5);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(SSLSocket r3, String r4, List<w> r5) throws IOException {
        if (r4 == null) goto L4;
        this.f56678d.c(r3, new Object[]{Boolean.TRUE});
        this.f56679e.c(r3, new Object[]{r4});
    L4:
        f<Socket> r6 = this.f56681g;
        if (r6 != null) goto L7;
        return;
    L7:
        if (r6.a(r3) == false) goto L11;
        Object[] r7 = {g.b(r5)};
        this.f56681g.d(r3, r7);
        return;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public com.mbridge.msdk.thrid.okhttp.internal.tls.e b(X509TrustManager r4) {
        Method r3 = r4.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", new Class[]{X509Certificate.class});     // Catch: NoSuchMethodException -> L4
        r3.setAccessible(true);     // Catch: NoSuchMethodException -> L4
        return new C0320b(r4, r3);
    L5:
        return super.b(r4);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(int r6, String r7, @Nullable Throwable r8) {
        int r3 = 5;
        if (r6 == 5) goto L7;
        r3 = 3;
    L7:
        if (r8 == null) goto L9;
        r7 = r7 + '\n' + Log.getStackTraceString(r8);
    L9:
        int r9 = r7.length();
        int r4 = 0;
    L10:
        if (r4 >= r9) goto L19;
        int r5 = r7.indexOf(10, r4);
        if (r5 != (-1)) goto L15;
        r5 = r9;
    L15:
        int r10 = Math.min(r5, r4 + 4000);
        Log.println(r3, "OkHttp", r7.substring(r4, r10));
        if (r10 >= r5) goto L17;
        r4 = r10;
        goto L15
    L17:
        r4 = r10 + 1;
        goto L10
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public Object a(String r3) {
        return this.f56682h.a(r3);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(String r3, Object r4) {
        if (this.f56682h.a(r4) == true) goto L6;
        a(5, r3, null);
        return;
    }

    private boolean a(String r3, Class<?> r4, Object r5) throws InvocationTargetException, IllegalAccessException {
        return ((Boolean) r4.getMethod("isCleartextTrafficPermitted", null).invoke(r5, null)).booleanValue();
    L5:
        return super.b(r3);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public com.mbridge.msdk.thrid.okhttp.internal.tls.c a(X509TrustManager r6) {
        Class<?> r3 = Class.forName("android.net.http.X509TrustManagerExtensions");     // Catch: Exception -> L5
        return new a(r3.getConstructor(new Class[]{X509TrustManager.class}).newInstance(new Object[]{r6}), r3.getMethod("checkServerTrusted", new Class[]{X509Certificate[].class, String.class, String.class}));
    L6:
        return super.a(r6);
    }
}
