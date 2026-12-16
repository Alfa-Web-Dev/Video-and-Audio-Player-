package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpClientConnection;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpInetConnection;
import cz.msebera.android.httpclient.params.HttpParams;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface OperatedClientConnection extends HttpClientConnection, HttpInetConnection {
    Socket getSocket();

    HttpHost getTargetHost();

    boolean isSecure();

    void openCompleted(boolean r3, HttpParams r4) throws IOException;

    void opening(Socket r3, HttpHost r4) throws IOException;

    void update(Socket r3, HttpHost r4, boolean r5, HttpParams r6) throws IOException;
}
