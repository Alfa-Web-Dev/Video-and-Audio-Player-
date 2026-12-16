package cz.msebera.android.httpclient.impl.execchain;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.conn.EofSensorInputStream;
import cz.msebera.android.httpclient.conn.EofSensorWatcher;
import cz.msebera.android.httpclient.entity.HttpEntityWrapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;

/* JADX INFO: loaded from: classes6.dex */
class ResponseEntityProxy extends HttpEntityWrapper implements EofSensorWatcher {
    private final ConnectionHolder connHolder;

    ResponseEntityProxy(HttpEntity r3, ConnectionHolder r4) {
        super(r3);
        this.connHolder = r4;
    }

    private void abortConnection() {
        ConnectionHolder r3 = this.connHolder;
        if (r3 == null) goto L6;
        r3.abortConnection();
        return;
    }

    private void cleanup() throws IOException {
        ConnectionHolder r3 = this.connHolder;
        if (r3 == null) goto L6;
        r3.close();
        return;
    }

    public static void enchance(HttpResponse r3, ConnectionHolder r4) {
        HttpEntity r5 = r3.getEntity();
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.isStreaming() == false) goto L10;
        if (r4 == null) goto L11;
        r3.setEntity(new ResponseEntityProxy(r5, r4));
        return;
    L11:
        return;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public void consumeContent() throws IOException {
        releaseConnection();
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
    public boolean eofDetected(InputStream r3) throws IOException {
        if (r3 != null) goto L20;
    L10:
        releaseConnection();     // Catch: Throwable -> L4 RuntimeException -> L6 IOException -> L8
        cleanup();
        return false;
    L8:
        e = move-exception;
        abortConnection();     // Catch: Throwable -> L4
        throw e;     // Catch: Throwable -> L4
    L6:
        e = move-exception;
        abortConnection();     // Catch: Throwable -> L4
        throw e;     // Catch: Throwable -> L4
    L20:
        r3.close();     // Catch: Throwable -> L4 RuntimeException -> L6 IOException -> L8
    L4:
        th = move-exception;
        cleanup();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException {
        return new EofSensorInputStream(this.wrappedEntity.getContent(), this);
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    public void releaseConnection() {
        ConnectionHolder r3 = this.connHolder;
        if (r3 == null) goto L6;
        r3.releaseConnection();
        return;
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
    public boolean streamAbort(InputStream r3) throws IOException {
        cleanup();
        return false;
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
    public boolean streamClosed(InputStream r3) throws IOException {
        ConnectionHolder r4 = this.connHolder;     // Catch: Throwable -> L7 RuntimeException -> L9 IOException -> L11
        if (r4 != null) goto L5;
    L13:
        boolean r5 = false;
    L14:
        if (r3 != null) goto L30;
    L18:
        releaseConnection();     // Catch: Throwable -> L7 RuntimeException -> L9 IOException -> L11 SocketException -> L16
    L21:
        cleanup();
        return false;
    L16:
        e = move-exception;
        if (r5 == false) goto L21;
        throw e;     // Catch: Throwable -> L7 RuntimeException -> L9 IOException -> L11
    L30:
        r3.close();     // Catch: Throwable -> L7 RuntimeException -> L9 IOException -> L11 SocketException -> L16
        goto L18
    L5:
        if (r4.isReleased() == true) goto L13;
        r5 = true;
    L7:
        th = move-exception;
        cleanup();
        throw th;
    L11:
        e = move-exception;
        abortConnection();     // Catch: Throwable -> L7
        throw e;     // Catch: Throwable -> L7
    L9:
        e = move-exception;
        abortConnection();     // Catch: Throwable -> L7
        throw e;     // Catch: Throwable -> L7
    }

    public String toString() {
        return "ResponseEntityProxy{" + this.wrappedEntity + '}';
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r3) throws IOException {
        if (r3 != null) goto L20;
    L10:
        releaseConnection();     // Catch: Throwable -> L4 RuntimeException -> L6 IOException -> L8
        cleanup();
        return;
    L6:
        e = move-exception;
        abortConnection();     // Catch: Throwable -> L4
        throw e;     // Catch: Throwable -> L4
    L8:
        e = move-exception;
        abortConnection();     // Catch: Throwable -> L4
        throw e;     // Catch: Throwable -> L4
    L20:
        this.wrappedEntity.writeTo(r3);     // Catch: Throwable -> L4 RuntimeException -> L6 IOException -> L8
    L4:
        th = move-exception;
        cleanup();
        throw th;
    }
}
