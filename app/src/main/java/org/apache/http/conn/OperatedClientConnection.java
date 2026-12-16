package org.apache.http.conn;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.HttpClientConnection;
import org.apache.http.HttpHost;
import org.apache.http.HttpInetConnection;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public interface OperatedClientConnection extends HttpClientConnection, HttpInetConnection {
    Socket getSocket();

    HttpHost getTargetHost();

    boolean isSecure();

    void openCompleted(boolean r3, HttpParams r4) throws IOException;

    void opening(Socket r3, HttpHost r4) throws IOException;

    void update(Socket r3, HttpHost r4, boolean r5, HttpParams r6) throws IOException;
}
