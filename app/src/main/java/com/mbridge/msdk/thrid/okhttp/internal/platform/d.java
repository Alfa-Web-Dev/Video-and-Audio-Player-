package com.mbridge.msdk.thrid.okhttp.internal.platform;

import com.mbridge.msdk.thrid.okhttp.w;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
final class d extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Method f56690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Method f56691d;

    d(Method r3, Method r4) {
        this.f56690c = r3;
        this.f56691d = r4;
    }

    public static d h() {
        return new d(SSLParameters.class.getMethod("setApplicationProtocols", new Class[]{String[].class}), SSLSocket.class.getMethod("getApplicationProtocol", null));
    L5:
        return null;
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    public void a(SSLSocket r3, String r4, List<w> r5) {
        SSLParameters r6 = r3.getSSLParameters();     // Catch: Throwable -> L4 IllegalAccessException -> L6
        List<String> r7 = g.a(r5);     // Catch: Throwable -> L4 IllegalAccessException -> L6
        this.f56690c.invoke(r6, new Object[]{r7.toArray(new String[r7.size()])});     // Catch: Throwable -> L4 IllegalAccessException -> L6
        r3.setSSLParameters(r6);     // Catch: Throwable -> L4 IllegalAccessException -> L6
        return;
    L4:
        e = move-exception;
        throw com.mbridge.msdk.thrid.okhttp.internal.c.a("unable to set ssl parameters", e);
    }

    @Override // com.mbridge.msdk.thrid.okhttp.internal.platform.g
    @Nullable
    public String b(SSLSocket r4) {
        String r5 = (String) this.f56691d.invoke(r4, null);     // Catch: IllegalAccessException -> L9 InvocationTargetException -> L11
        if (r5 == null) goto L13;
        if (r5.equals("") == true) goto L13;
        return r5;
    L13:
        return null;
    L9:
        e = move-exception;
        throw com.mbridge.msdk.thrid.okhttp.internal.c.a("failed to get ALPN selected protocol", e);
    L11:
        e = move-exception;
        if ((e.getCause() instanceof UnsupportedOperationException) == false) goto L20;
        return null;
    L20:
        throw com.mbridge.msdk.thrid.okhttp.internal.c.a("failed to get ALPN selected protocol", e);
    }
}
