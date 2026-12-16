package org.apache.http.conn.scheme;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import org.apache.http.annotation.Immutable;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class PlainSocketFactory implements SocketFactory, SchemeSocketFactory {
    private final HostNameResolver nameResolver;

    @Deprecated
    public PlainSocketFactory(HostNameResolver r3) {
        this.nameResolver = r3;
    }

    public static PlainSocketFactory getSocketFactory() {
        return new PlainSocketFactory();
    }

    @Override // org.apache.http.conn.scheme.SchemeSocketFactory
    public Socket connectSocket(Socket r3, InetSocketAddress r4, InetSocketAddress r5, HttpParams r6) throws IOException, ConnectTimeoutException {
        if (r4 == null) goto L16;
        if (r6 == null) goto L14;
        if (r3 != null) goto L6;
        r3 = createSocket();
    L6:
        if (r5 == null) goto L8;
        r3.setReuseAddress(HttpConnectionParams.getSoReuseaddr(r6));
        r3.bind(r5);
    L8:
        int r7 = HttpConnectionParams.getConnectionTimeout(r6);
        r3.setSoTimeout(HttpConnectionParams.getSoTimeout(r6));     // Catch: SocketTimeoutException -> L11
        r3.connect(r4, r7);     // Catch: SocketTimeoutException -> L11
        return r3;
    L12:
        throw new ConnectTimeoutException("Connect to " + r4 + " timed out");
    L14:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    L16:
        throw new IllegalArgumentException("Remote address may not be null");
    }

    @Override // org.apache.http.conn.scheme.SchemeSocketFactory
    public Socket createSocket(HttpParams r3) {
        return new Socket();
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public final boolean isSecure(Socket r3) throws IllegalArgumentException {
        if (r3 == null) goto L10;
        if (r3.isClosed() == true) goto L8;
        return false;
    L8:
        throw new IllegalArgumentException("Socket is closed.");
    L10:
        throw new IllegalArgumentException("Socket may not be null.");
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() {
        return new Socket();
    }

    public PlainSocketFactory() {
        this.nameResolver = null;
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    @Deprecated
    public Socket connectSocket(Socket r3, String r4, int r5, InetAddress r6, int r7, HttpParams r8) throws IOException, UnknownHostException, ConnectTimeoutException {
        if (r6 != null) goto L6;
        if (r7 > 0) goto L6;
        InetSocketAddress r9 = null;
    L9:
        HostNameResolver r10 = this.nameResolver;
        if (r10 == null) goto L12;
        InetAddress r11 = r10.resolve(r4);
    L14:
        return connectSocket(r3, new InetSocketAddress(r11, r5), r9, r8);
    L12:
        r11 = InetAddress.getByName(r4);
    L6:
        if (r7 >= 0) goto L8;
        r7 = 0;
    L8:
        r9 = new InetSocketAddress(r6, r7);
        goto L9
    }
}
