package org.apache.http.conn.scheme;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
class SocketFactoryAdaptor implements SocketFactory {
    private final SchemeSocketFactory factory;

    SocketFactoryAdaptor(SchemeSocketFactory r3) {
        this.factory = r3;
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public Socket connectSocket(Socket r3, String r4, int r5, InetAddress r6, int r7, HttpParams r8) throws IOException, UnknownHostException, ConnectTimeoutException {
        if (r6 != null) goto L6;
        if (r7 > 0) goto L6;
        InetSocketAddress r9 = null;
    L9:
        InetSocketAddress r10 = new InetSocketAddress(InetAddress.getByName(r4), r5);
        return this.factory.connectSocket(r3, r10, r9, r8);
    L6:
        if (r7 >= 0) goto L8;
        r7 = 0;
    L8:
        r9 = new InetSocketAddress(r6, r7);
        goto L9
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        BasicHttpParams r3 = new BasicHttpParams();
        return this.factory.createSocket(r3);
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (this != r3) goto L9;
        return true;
    L9:
        if ((r3 instanceof SocketFactoryAdaptor) == false) goto L13;
        return this.factory.equals(((SocketFactoryAdaptor) r3).factory);
    L13:
        return this.factory.equals(r3);
    }

    public SchemeSocketFactory getFactory() {
        return this.factory;
    }

    public int hashCode() {
        return this.factory.hashCode();
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public boolean isSecure(Socket r3) throws IllegalArgumentException {
        return this.factory.isSecure(r3);
    }
}
