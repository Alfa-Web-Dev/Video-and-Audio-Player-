package com.malmstein.fenster.nanohttpd.core.protocols.http;

import com.malmstein.fenster.nanohttpd.core.protocols.http.tempfiles.ITempFileManager;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public class ClientHandler implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NanoHTTPD f50623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InputStream f50624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Socket f50625c;

    public ClientHandler(NanoHTTPD r3, InputStream r4, Socket r5) {
        this.f50623a = r3;
        this.f50624b = r4;
        this.f50625c = r5;
    }

    public void a() {
        NanoHTTPD.l(this.f50624b);
        NanoHTTPD.l(this.f50625c);
    }

    @Override // java.lang.Runnable
    public void run() {
        OutputStream r3 = null;
        OutputStream r6 = this.f50625c.getOutputStream();     // Catch: Throwable -> L16 Exception -> L18
        ITempFileManager r4 = (ITempFileManager) this.f50623a.g().create();     // Catch: Throwable -> L9 Exception -> L11
        HTTPSession r5 = new HTTPSession(this.f50623a, r4, this.f50624b, r6, this.f50625c.getInetAddress());     // Catch: Throwable -> L9 Exception -> L11
    L6:
        if (this.f50625c.isClosed() == true) goto L13;
        r5.e();     // Catch: Throwable -> L9 Exception -> L11
    L13:
        NanoHTTPD.l(r6);
    L14:
        NanoHTTPD.l(this.f50624b);
        NanoHTTPD.l(this.f50625c);
        this.f50623a.f50653h.c(this);
        return;
    L11:
        e = e;
        r3 = r6;
    L20:
        if ((e instanceof SocketException) == false) goto L24;
        if ("NanoHttpd Shutdown".equals(e.getMessage()) == false) goto L24;
    L26:
        NanoHTTPD.l(r3);
    L24:
        if ((e instanceof SocketTimeoutException) == true) goto L26;
        NanoHTTPD.f50644m.d(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", e);     // Catch: Throwable -> L16
    L9:
        th = th;
        r3 = r6;
    L27:
        NanoHTTPD.l(r3);
        NanoHTTPD.l(this.f50624b);
        NanoHTTPD.l(this.f50625c);
        this.f50623a.f50653h.c(this);
        throw th;
    L18:
        e = e;
    L16:
        th = th;
        goto L27
    }
}
