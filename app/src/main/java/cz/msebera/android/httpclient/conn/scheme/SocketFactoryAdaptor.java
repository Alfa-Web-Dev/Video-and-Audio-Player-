package cz.msebera.android.httpclient.conn.scheme;

import cz.msebera.android.httpclient.conn.ConnectTimeoutException;
import cz.msebera.android.httpclient.params.BasicHttpParams;
import cz.msebera.android.httpclient.params.HttpParams;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
class SocketFactoryAdaptor implements SocketFactory {
    private final SchemeSocketFactory factory;

    SocketFactoryAdaptor(SchemeSocketFactory r3) {
        this.factory = r3;
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    public Socket connectSocket(Socket r3, String r4, int r5, InetAddress r6, int r7, HttpParams r8) throws IOException, UnknownHostException, ConnectTimeoutException {
        if (r6 != null) goto L7;
        if (r7 > 0) goto L7;
        InetSocketAddress r9 = null;
    L11:
        InetSocketAddress r10 = new InetSocketAddress(InetAddress.getByName(r4), r5);
        return this.factory.connectSocket(r3, r10, r9, r8);
    L7:
        if (r7 > 0) goto L10;
        r7 = 0;
    L10:
        r9 = new InetSocketAddress(r6, r7);
        goto L11
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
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

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    public boolean isSecure(Socket r3) throws IllegalArgumentException {
        return this.factory.isSecure(r3);
    }
}
