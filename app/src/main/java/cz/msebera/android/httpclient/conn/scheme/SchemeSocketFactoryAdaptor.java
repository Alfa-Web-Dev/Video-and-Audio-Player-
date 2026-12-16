package cz.msebera.android.httpclient.conn.scheme;

import cz.msebera.android.httpclient.conn.ConnectTimeoutException;
import cz.msebera.android.httpclient.params.HttpParams;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
class SchemeSocketFactoryAdaptor implements SchemeSocketFactory {
    private final SocketFactory factory;

    SchemeSocketFactoryAdaptor(SocketFactory r3) {
        this.factory = r3;
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public Socket connectSocket(Socket r8, InetSocketAddress r9, InetSocketAddress r10, HttpParams r11) throws IOException, UnknownHostException, ConnectTimeoutException {
        String r3 = r9.getHostName();
        int r4 = r9.getPort();
        if (r10 == null) goto L6;
        InetAddress r12 = r10.getAddress();
        int r13 = r10.getPort();
    L5:
        InetAddress r5 = r12;
        int r6 = r13;
        return this.factory.connectSocket(r8, r3, r4, r5, r6, r11);
    L6:
        r12 = null;
        r13 = 0;
        goto L5
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public Socket createSocket(HttpParams r3) throws IOException {
        return this.factory.createSocket();
    }

    public boolean equals(Object r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (this != r3) goto L9;
        return true;
    L9:
        if ((r3 instanceof SchemeSocketFactoryAdaptor) == false) goto L13;
        return this.factory.equals(((SchemeSocketFactoryAdaptor) r3).factory);
    L13:
        return this.factory.equals(r3);
    }

    public SocketFactory getFactory() {
        return this.factory;
    }

    public int hashCode() {
        return this.factory.hashCode();
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public boolean isSecure(Socket r3) throws IllegalArgumentException {
        return this.factory.isSecure(r3);
    }
}
