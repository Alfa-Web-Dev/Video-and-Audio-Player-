package cz.msebera.android.httpclient.conn;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface ClientConnectionRequest {
    void abortRequest();

    ManagedClientConnection getConnection(long r3, TimeUnit r4) throws InterruptedException, ConnectionPoolTimeoutException;
}
