package org.apache.http.conn;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public interface ClientConnectionRequest {
    void abortRequest();

    ManagedClientConnection getConnection(long r3, TimeUnit r4) throws InterruptedException, ConnectionPoolTimeoutException;
}
