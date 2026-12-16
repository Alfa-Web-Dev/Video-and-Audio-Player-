package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface ManagedClientConnection extends HttpRoutedConnection, ManagedHttpClientConnection, ConnectionReleaseTrigger {
    @Override // cz.msebera.android.httpclient.conn.HttpRoutedConnection
    HttpRoute getRoute();

    @Override // cz.msebera.android.httpclient.conn.HttpRoutedConnection, cz.msebera.android.httpclient.conn.ManagedHttpClientConnection
    SSLSession getSSLSession();

    Object getState();

    boolean isMarkedReusable();

    @Override // cz.msebera.android.httpclient.conn.HttpRoutedConnection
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
