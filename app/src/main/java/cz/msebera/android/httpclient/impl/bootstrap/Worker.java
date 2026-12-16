package cz.msebera.android.httpclient.impl.bootstrap;

import cz.msebera.android.httpclient.ExceptionLogger;
import cz.msebera.android.httpclient.HttpServerConnection;
import cz.msebera.android.httpclient.protocol.BasicHttpContext;
import cz.msebera.android.httpclient.protocol.HttpCoreContext;
import cz.msebera.android.httpclient.protocol.HttpService;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
class Worker implements Runnable {
    private final HttpServerConnection conn;
    private final ExceptionLogger exceptionLogger;
    private final HttpService httpservice;

    Worker(HttpService r3, HttpServerConnection r4, ExceptionLogger r5) {
        this.httpservice = r3;
        this.conn = r4;
        this.exceptionLogger = r5;
    }

    public HttpServerConnection getConnection() {
        return this.conn;
    }

    @Override // java.lang.Runnable
    public void run() {
        BasicHttpContext r3 = new BasicHttpContext();     // Catch: Throwable -> L8 Exception -> L10
        HttpCoreContext r4 = HttpCoreContext.adapt(r3);     // Catch: Throwable -> L8 Exception -> L10
    L4:
        if (Thread.interrupted() == true) goto L12;
        if (this.conn.isOpen() == false) goto L12;
        this.httpservice.handleRequest(this.conn, r4);     // Catch: Throwable -> L8 Exception -> L10
        r3.clear();     // Catch: Throwable -> L8 Exception -> L10
    L12:
        this.conn.close();     // Catch: Throwable -> L8 Exception -> L10
        this.conn.shutdown();     // Catch: IOException -> L15
        return;
    L8:
        th = move-exception;
        this.conn.shutdown();     // Catch: IOException -> L22
    L24:
        throw th;
    L22:
        e = move-exception;
        this.exceptionLogger.log(e);
    L10:
        e = move-exception;
        this.exceptionLogger.log(e);     // Catch: Throwable -> L8
        this.conn.shutdown();     // Catch: IOException -> L15
        return;
    L15:
        e = move-exception;
        this.exceptionLogger.log(e);
    }
}
