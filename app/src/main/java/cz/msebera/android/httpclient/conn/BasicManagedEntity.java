package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.entity.HttpEntityWrapper;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.EntityUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class BasicManagedEntity extends HttpEntityWrapper implements ConnectionReleaseTrigger, EofSensorWatcher {
    protected final boolean attemptReuse;
    protected ManagedClientConnection managedConn;

    public BasicManagedEntity(HttpEntity r3, ManagedClientConnection r4, boolean r5) {
        super(r3);
        Args.notNull(r4, "Connection");
        this.managedConn = r4;
        this.attemptReuse = r5;
    }

    private void ensureConsumed() throws IOException {
        ManagedClientConnection r3 = this.managedConn;
        if (r3 != null) goto L15;
        return;
    L15:
    L8:
        th = move-exception;
        releaseManagedConnection();
        throw th;
    L6:
        if (this.attemptReuse == false) goto L10;
        EntityUtils.consume(this.wrappedEntity);     // Catch: Throwable -> L8
        this.managedConn.markReusable();     // Catch: Throwable -> L8
    L11:
        releaseManagedConnection();
        return;
    L10:
        r3.unmarkReusable();     // Catch: Throwable -> L8
        goto L11
    }

    @Override // cz.msebera.android.httpclient.conn.ConnectionReleaseTrigger
    public void abortConnection() throws IOException {
        ManagedClientConnection r3 = this.managedConn;
        if (r3 != null) goto L12;
        return;
    L12:
        r3.abortConnection();     // Catch: Throwable -> L8
        this.managedConn = null;
        return;
    L8:
        th = move-exception;
        this.managedConn = null;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    @Deprecated
    public void consumeContent() throws IOException {
        ensureConsumed();
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
    public boolean eofDetected(InputStream r3) throws IOException {
        ManagedClientConnection r4 = this.managedConn;     // Catch: Throwable -> L7
        if (r4 != null) goto L5;
    L10:
        releaseManagedConnection();
        return false;
    L5:
        if (this.attemptReuse == false) goto L9;
        r3.close();     // Catch: Throwable -> L7
        this.managedConn.markReusable();     // Catch: Throwable -> L7
        goto L10
    L9:
        r4.unmarkReusable();     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        releaseManagedConnection();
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

    @Override // cz.msebera.android.httpclient.conn.ConnectionReleaseTrigger
    public void releaseConnection() throws IOException {
        ensureConsumed();
    }

    protected void releaseManagedConnection() throws IOException {
        ManagedClientConnection r3 = this.managedConn;
        if (r3 != null) goto L12;
        return;
    L12:
        r3.releaseConnection();     // Catch: Throwable -> L8
        this.managedConn = null;
        return;
    L8:
        th = move-exception;
        this.managedConn = null;
        throw th;
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
    public boolean streamAbort(InputStream r3) throws IOException {
        ManagedClientConnection r4 = this.managedConn;
        if (r4 == null) goto L7;
        r4.abortConnection();
        return false;
    L7:
        return false;
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
    public boolean streamClosed(InputStream r3) throws IOException {
        ManagedClientConnection r4 = this.managedConn;     // Catch: Throwable -> L9
        if (r4 != null) goto L5;
    L16:
        releaseManagedConnection();
        return false;
    L5:
        if (this.attemptReuse == false) goto L15;
        boolean r5 = r4.isOpen();     // Catch: Throwable -> L9
        r3.close();     // Catch: Throwable -> L9 SocketException -> L11
        this.managedConn.markReusable();     // Catch: Throwable -> L9 SocketException -> L11
    L11:
        e = move-exception;
        if (r5 == false) goto L16;
        throw e;     // Catch: Throwable -> L9
    L15:
        r4.unmarkReusable();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        releaseManagedConnection();
        throw th;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r3) throws IOException {
        super.writeTo(r3);
        ensureConsumed();
    }
}
