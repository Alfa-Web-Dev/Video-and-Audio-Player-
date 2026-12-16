package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class BasicEofSensorWatcher implements EofSensorWatcher {
    protected final boolean attemptReuse;
    protected final ManagedClientConnection managedConn;

    public BasicEofSensorWatcher(ManagedClientConnection r3, boolean r4) {
        Args.notNull(r3, "Connection");
        this.managedConn = r3;
        this.attemptReuse = r4;
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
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

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
    public boolean streamAbort(InputStream r3) throws IOException {
        this.managedConn.abortConnection();
        return false;
    }

    @Override // cz.msebera.android.httpclient.conn.EofSensorWatcher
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
