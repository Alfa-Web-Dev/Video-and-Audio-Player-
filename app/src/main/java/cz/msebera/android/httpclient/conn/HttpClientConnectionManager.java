package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpClientConnection;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpClientConnectionManager {
    void closeExpiredConnections();

    void closeIdleConnections(long r3, TimeUnit r4);

    void connect(HttpClientConnection r3, HttpRoute r4, int r5, HttpContext r6) throws IOException;

    void releaseConnection(HttpClientConnection r3, Object r4, long r5, TimeUnit r6);

    ConnectionRequest requestConnection(HttpRoute r3, Object r4);

    void routeComplete(HttpClientConnection r3, HttpRoute r4, HttpContext r5) throws IOException;

    void shutdown();

    void upgrade(HttpClientConnection r3, HttpRoute r4, HttpContext r5) throws IOException;
}
