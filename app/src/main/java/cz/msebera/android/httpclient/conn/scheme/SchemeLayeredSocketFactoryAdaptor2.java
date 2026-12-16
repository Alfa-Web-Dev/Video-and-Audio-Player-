package cz.msebera.android.httpclient.conn.scheme;

import cz.msebera.android.httpclient.conn.ConnectTimeoutException;
import cz.msebera.android.httpclient.params.HttpParams;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
class SchemeLayeredSocketFactoryAdaptor2 implements SchemeLayeredSocketFactory {
    private final LayeredSchemeSocketFactory factory;

    SchemeLayeredSocketFactoryAdaptor2(LayeredSchemeSocketFactory r3) {
        this.factory = r3;
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public Socket connectSocket(Socket r3, InetSocketAddress r4, InetSocketAddress r5, HttpParams r6) throws IOException, UnknownHostException, ConnectTimeoutException {
        return this.factory.connectSocket(r3, r4, r5, r6);
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeLayeredSocketFactory
    public Socket createLayeredSocket(Socket r3, String r4, int r5, HttpParams r6) throws IOException, UnknownHostException {
        return this.factory.createLayeredSocket(r3, r4, r5, true);
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public Socket createSocket(HttpParams r3) throws IOException {
        return this.factory.createSocket(r3);
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public boolean isSecure(Socket r3) throws IllegalArgumentException {
        return this.factory.isSecure(r3);
    }
}
