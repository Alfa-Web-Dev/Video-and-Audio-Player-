package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class BasicEofSensorWatcher implements EofSensorWatcher {
    protected final boolean attemptReuse;
    protected final ManagedClientConnection managedConn;

    public BasicEofSensorWatcher(ManagedClientConnection r3, boolean r4) {
        if (r3 == null) goto L7;
        this.managedConn = r3;
        this.attemptReuse = r4;
        return;
    L7:
        throw new IllegalArgumentException("Connection may not be null.");
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    public boolean eofDetected(InputStream r3) throws IOException {
    L6:
        th = move-exception;
        this.managedConn.releaseConnection();
        throw th;
    L3:
        if (this.attemptReuse == false) goto L8;
        r3.close();     // Catch: Throwable -> L6
        this.managedConn.markReusable();     // Catch: Throwable -> L6
    L8:
        this.managedConn.releaseConnection();
        return false;
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    public boolean streamAbort(InputStream r3) throws IOException {
        this.managedConn.abortConnection();
        return false;
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    public boolean streamClosed(InputStream r3) throws IOException {
    L6:
        th = move-exception;
        this.managedConn.releaseConnection();
        throw th;
    L3:
        if (this.attemptReuse == false) goto L8;
        r3.close();     // Catch: Throwable -> L6
        this.managedConn.markReusable();     // Catch: Throwable -> L6
    L8:
        this.managedConn.releaseConnection();
        return false;
    }
}
