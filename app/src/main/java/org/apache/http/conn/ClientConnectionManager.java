package org.apache.http.conn;

import java.util.concurrent.TimeUnit;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.conn.scheme.SchemeRegistry;

/* JADX INFO: loaded from: classes7.dex */
public interface ClientConnectionManager {
    void closeExpiredConnections();

    void closeIdleConnections(long r3, TimeUnit r4);

    SchemeRegistry getSchemeRegistry();

    void releaseConnection(ManagedClientConnection r3, long r4, TimeUnit r5);

    ClientConnectionRequest requestConnection(HttpRoute r3, Object r4);

    void shutdown();
}
