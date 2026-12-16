package com.mbridge.msdk.thrid.okhttp.internal;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.c0;
import com.mbridge.msdk.thrid.okhttp.i;
import com.mbridge.msdk.thrid.okhttp.internal.connection.g;
import com.mbridge.msdk.thrid.okhttp.j;
import com.mbridge.msdk.thrid.okhttp.r;
import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f56356a;

    public a() {
    }

    public abstract int a(a0.a r3);

    public abstract com.mbridge.msdk.thrid.okhttp.internal.connection.c a(i r3, com.mbridge.msdk.thrid.okhttp.a r4, g r5, c0 r6);

    public abstract com.mbridge.msdk.thrid.okhttp.internal.connection.d a(i r3);

    @Nullable
    public abstract IOException a(com.mbridge.msdk.thrid.okhttp.d r3, @Nullable IOException r4);

    public abstract Socket a(i r3, com.mbridge.msdk.thrid.okhttp.a r4, g r5);

    public abstract void a(j r3, SSLSocket r4, boolean r5);

    public abstract void a(r.a r3, String r4);

    public abstract void a(r.a r3, String r4, String r5);

    public abstract boolean a(com.mbridge.msdk.thrid.okhttp.a r3, com.mbridge.msdk.thrid.okhttp.a r4);

    public abstract boolean a(i r3, com.mbridge.msdk.thrid.okhttp.internal.connection.c r4);

    public abstract void b(i r3, com.mbridge.msdk.thrid.okhttp.internal.connection.c r4);
}
