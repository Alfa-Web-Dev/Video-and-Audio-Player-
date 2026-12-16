package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BasicManagedEntity extends HttpEntityWrapper implements ConnectionReleaseTrigger, EofSensorWatcher {
    protected final boolean attemptReuse;
    protected ManagedClientConnection managedConn;

    public BasicManagedEntity(HttpEntity r3, ManagedClientConnection r4, boolean r5) {
        super(r3);
        if (r4 == null) goto L7;
        this.managedConn = r4;
        this.attemptReuse = r5;
        return;
    L7:
        throw new IllegalArgumentException("Connection may not be null.");
    }

    private void ensureConsumed() throws IOException {
        if (this.managedConn != null) goto L15;
        return;
    L15:
    L9:
        th = move-exception;
        releaseManagedConnection();
        throw th;
    L6:
        if (this.attemptReuse == false) goto L11;
        EntityUtils.consume(this.wrappedEntity);     // Catch: Throwable -> L9
        this.managedConn.markReusable();     // Catch: Throwable -> L9
    L11:
        releaseManagedConnection();
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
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

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    @Deprecated
    public void consumeContent() throws IOException {
        ensureConsumed();
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    public boolean eofDetected(InputStream r3) throws IOException {
    L8:
        th = move-exception;
        releaseManagedConnection();
        throw th;
    L3:
        if (this.attemptReuse == true) goto L5;
    L10:
        releaseManagedConnection();
        return false;
    L5:
        if (this.managedConn == null) goto L10;
        r3.close();     // Catch: Throwable -> L8
        this.managedConn.markReusable();     // Catch: Throwable -> L8
        goto L10
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return new EofSensorInputStream(this.wrappedEntity.getContent(), this);
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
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

    @Override // org.apache.http.conn.EofSensorWatcher
    public boolean streamAbort(InputStream r3) throws IOException {
        ManagedClientConnection r4 = this.managedConn;
        if (r4 == null) goto L7;
        r4.abortConnection();
        return false;
    L7:
        return false;
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    public boolean streamClosed(InputStream r3) throws IOException {
    L8:
        th = move-exception;
        releaseManagedConnection();
        throw th;
    L3:
        if (this.attemptReuse == true) goto L5;
    L10:
        releaseManagedConnection();
        return false;
    L5:
        if (this.managedConn == null) goto L10;
        r3.close();     // Catch: Throwable -> L8
        this.managedConn.markReusable();     // Catch: Throwable -> L8
        goto L10
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public void writeTo(OutputStream r3) throws IOException {
        super.writeTo(r3);
        ensureConsumed();
    }
}
