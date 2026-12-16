package cz.msebera.android.httpclient.impl.execchain;

import cz.msebera.android.httpclient.HttpClientConnection;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.concurrent.Cancellable;
import cz.msebera.android.httpclient.conn.ConnectionReleaseTrigger;
import cz.msebera.android.httpclient.conn.HttpClientConnectionManager;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
class ConnectionHolder implements ConnectionReleaseTrigger, Cancellable, Closeable {
    private final HttpClientAndroidLog log;
    private final HttpClientConnection managedConn;
    private final HttpClientConnectionManager manager;
    private final AtomicBoolean released;
    private volatile boolean reusable;
    private volatile Object state;
    private volatile TimeUnit timeUnit;
    private volatile long validDuration;

    public ConnectionHolder(HttpClientAndroidLog r3, HttpClientConnectionManager r4, HttpClientConnection r5) {
        this.log = r3;
        this.manager = r4;
        this.managedConn = r5;
        this.released = new AtomicBoolean(false);
    }

    private void releaseConnection(boolean r9) {
        if (this.released.compareAndSet(false, true) == false) goto L30;
        HttpClientConnection r3 = this.managedConn;
        monitor-enter(r3);
        if (r9 == false) goto L32;
        this.manager.releaseConnection(this.managedConn, this.state, this.validDuration, this.timeUnit);     // Catch: Throwable -> L9
    L24:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L32:
        this.managedConn.close();     // Catch: Throwable -> L15 IOException -> L17
        this.log.debug("Connection discarded");     // Catch: Throwable -> L15 IOException -> L17
        HttpClientConnectionManager r4 = this.manager;     // Catch: Throwable -> L9
        HttpClientConnection r5 = this.managedConn;     // Catch: Throwable -> L9
    L23:
        r4.releaseConnection(r5, null, 0, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L9
        goto L24
    L17:
        e = move-exception;
        if (this.log.isDebugEnabled() == false) goto L22;
        this.log.debug(e.getMessage(), e);     // Catch: Throwable -> L15
    L22:
        r4 = this.manager;     // Catch: Throwable -> L9
        r5 = this.managedConn;     // Catch: Throwable -> L9
    L15:
        th = move-exception;
        this.manager.releaseConnection(this.managedConn, null, 0, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.conn.ConnectionReleaseTrigger
    public void abortConnection() {
        if (this.released.compareAndSet(false, true) == false) goto L24;
        HttpClientConnection r3 = this.managedConn;
        monitor-enter(r3);
        this.managedConn.shutdown();     // Catch: Throwable -> L11 IOException -> L13
        this.log.debug("Connection discarded");     // Catch: Throwable -> L11 IOException -> L13
        this.manager.releaseConnection(this.managedConn, null, 0, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L9
    L18:
        monitor-exit(r3);     // Catch: Throwable -> L9
        return;
    L13:
        e = move-exception;
        if (this.log.isDebugEnabled() == false) goto L17;
        this.log.debug(e.getMessage(), e);     // Catch: Throwable -> L11
    L17:
        this.manager.releaseConnection(this.managedConn, null, 0, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L9
    L11:
        th = move-exception;
        this.manager.releaseConnection(this.managedConn, null, 0, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L9
        throw th;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.concurrent.Cancellable
    public boolean cancel() {
        boolean r3 = this.released.get();
        this.log.debug("Cancelling request execution");
        abortConnection();
        return !r3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        releaseConnection(false);
    }

    public boolean isReleased() {
        return this.released.get();
    }

    public boolean isReusable() {
        return this.reusable;
    }

    public void markNonReusable() {
        this.reusable = false;
    }

    public void markReusable() {
        this.reusable = true;
    }

    public void setState(Object r3) {
        this.state = r3;
    }

    public void setValidFor(long r3, TimeUnit r4) {
        HttpClientConnection r5 = this.managedConn;
        monitor-enter(r5);
        this.validDuration = r3;     // Catch: Throwable -> L7
        this.timeUnit = r4;     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.conn.ConnectionReleaseTrigger
    public void releaseConnection() {
        releaseConnection(this.reusable);
    }
}
