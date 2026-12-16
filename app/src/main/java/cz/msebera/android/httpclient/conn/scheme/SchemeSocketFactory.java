package cz.msebera.android.httpclient.conn.scheme;

import cz.msebera.android.httpclient.conn.ConnectTimeoutException;
import cz.msebera.android.httpclient.params.HttpParams;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface SchemeSocketFactory {
    Socket connectSocket(Socket r3, InetSocketAddress r4, InetSocketAddress r5, HttpParams r6) throws IOException, UnknownHostException, ConnectTimeoutException;

    Socket createSocket(HttpParams r3) throws IOException;

    boolean isSecure(Socket r3) throws IllegalArgumentException;
}
