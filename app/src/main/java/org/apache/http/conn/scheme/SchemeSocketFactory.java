package org.apache.http.conn.scheme;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public interface SchemeSocketFactory {
    Socket connectSocket(Socket r3, InetSocketAddress r4, InetSocketAddress r5, HttpParams r6) throws IOException, UnknownHostException, ConnectTimeoutException;

    Socket createSocket(HttpParams r3) throws IOException;

    boolean isSecure(Socket r3) throws IllegalArgumentException;
}
