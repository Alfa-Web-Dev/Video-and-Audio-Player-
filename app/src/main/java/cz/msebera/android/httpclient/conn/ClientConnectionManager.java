package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.conn.scheme.SchemeRegistry;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface ClientConnectionManager {
    void closeExpiredConnections();

    void closeIdleConnections(long r3, TimeUnit r4);

    SchemeRegistry getSchemeRegistry();

    void releaseConnection(ManagedClientConnection r3, long r4, TimeUnit r5);

    ClientConnectionRequest requestConnection(HttpRoute r3, Object r4);

    void shutdown();
}
