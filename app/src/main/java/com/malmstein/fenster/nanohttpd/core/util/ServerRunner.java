package com.malmstein.fenster.nanohttpd.core.util;

import com.malmstein.fenster.nanohttpd.core.protocols.http.NanoHTTPD;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public class ServerRunner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f50742a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static CountDownLatch f50743b;

    static {
        f50742a = Logger.a(ServerRunner.class.getName());
    }

    public static void a(NanoHTTPD r6) {
        if (f50743b == null) goto L17;
        f50742a.c(Level.INFO, "Server is already started.\n");
        return;
    L17:
        f50743b = new CountDownLatch(1);     // Catch: IOException -> L8
        r6.p(5000, false);     // Catch: IOException -> L8
    L19:
        Logger r3 = f50742a;     // Catch: Throwable -> L12 Exception -> L15
        Level r4 = Level.INFO;     // Catch: Throwable -> L12 Exception -> L15
        r3.c(r4, "Server started.\n");     // Catch: Throwable -> L12 Exception -> L15
        f50743b.await();     // Catch: Throwable -> L12 Exception -> L15
    L11:
        r3.c(r4, "Server stopped.\n");
        r6.q();
        return;
    L15:
        r3 = f50742a;
        r4 = Level.INFO;
    L12:
        th = move-exception;
        f50742a.c(Level.INFO, "Server stopped.\n");
        r6.q();
        throw th;
    L8:
        e = move-exception;
        f50742a.c(Level.SEVERE, "Couldn't start server:\n" + e);
        System.exit(-1);
        goto L19
    }

    public static void b() {
        CountDownLatch r3 = f50743b;
        if (r3 != null) goto L6;
        f50742a.c(Level.SEVERE, "Server not started");
        return;
    L6:
        r3.countDown();
        f50743b = null;
    }
}
