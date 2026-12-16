package com.malmstein.fenster.nanohttpd.core.protocols.http;

import java.io.IOException;
import java.io.InputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public class ServerRunnable implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NanoHTTPD f50657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f50658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOException f50659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f50660d;

    public ServerRunnable(NanoHTTPD r3, int r4) {
        this.f50660d = false;
        this.f50657a = r3;
        this.f50658b = r4;
    }

    public IOException a() {
        return this.f50659c;
    }

    public boolean b() {
        return this.f50660d;
    }

    @Override // java.lang.Runnable
    public void run() {
        ServerSocket r3 = this.f50657a.e();     // Catch: IOException -> L5
        if (this.f50657a.f50646a == null) goto L7;
        NanoHTTPD r4 = this.f50657a;     // Catch: IOException -> L5
        InetSocketAddress r5 = new InetSocketAddress(r4.f50646a, r4.f50647b);     // Catch: IOException -> L5
    L8:
        r3.bind(r5);     // Catch: IOException -> L5
        this.f50660d = true;     // Catch: IOException -> L5
    L24:
        Socket r6 = this.f50657a.e().accept();     // Catch: IOException -> L12
        int r7 = this.f50658b;     // Catch: IOException -> L12
        if (r7 <= 0) goto L14;
        r6.setSoTimeout(r7);     // Catch: IOException -> L12
    L14:
        InputStream r8 = r6.getInputStream();     // Catch: IOException -> L12
        NanoHTTPD r9 = this.f50657a;     // Catch: IOException -> L12
        r9.f50653h.b(r9.a(r6, r8));     // Catch: IOException -> L12
    L18:
        if (this.f50657a.e().isClosed() == false) goto L24;
        return;
    L12:
        e = move-exception;
        NanoHTTPD.f50644m.d(Level.FINE, "Communication with the client broken", e);
        goto L18
    L7:
        r5 = new InetSocketAddress(this.f50657a.f50647b);     // Catch: IOException -> L5
    L5:
        e = move-exception;
        this.f50659c = e;
    }
}
