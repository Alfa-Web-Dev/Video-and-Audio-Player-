package org.apache.http.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpHost;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface ManagedClientConnection extends HttpClientConnection, HttpRoutedConnection, ConnectionReleaseTrigger {
    @Override // org.apache.http.conn.HttpRoutedConnection
    HttpRoute getRoute();

    @Override // org.apache.http.conn.HttpRoutedConnection
    SSLSession getSSLSession();

    Object getState();

    boolean isMarkedReusable();

    @Override // org.apache.http.conn.HttpRoutedConnection
    boolean isSecure();

    void layerProtocol(HttpContext r3, HttpParams r4) throws IOException;

    void markReusable();

    void open(HttpRoute r3, HttpContext r4, HttpParams r5) throws IOException;

    void setIdleDuration(long r3, TimeUnit r4);

    void setState(Object r3);

    void tunnelProxy(HttpHost r3, boolean r4, HttpParams r5) throws IOException;

    void tunnelTarget(boolean r3, HttpParams r4) throws IOException;

    void unmarkReusable();
}
