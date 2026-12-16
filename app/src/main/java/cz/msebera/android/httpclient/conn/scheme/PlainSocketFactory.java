package cz.msebera.android.httpclient.conn.scheme;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.ConnectTimeoutException;
import cz.msebera.android.httpclient.params.HttpConnectionParams;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public class PlainSocketFactory implements SocketFactory, SchemeSocketFactory {
    private final HostNameResolver nameResolver;

    @Deprecated
    public PlainSocketFactory(HostNameResolver r3) {
        this.nameResolver = r3;
    }

    public static PlainSocketFactory getSocketFactory() {
        return new PlainSocketFactory();
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public Socket connectSocket(Socket r3, InetSocketAddress r4, InetSocketAddress r5, HttpParams r6) throws IOException, ConnectTimeoutException {
        Args.notNull(r4, "Remote address");
        Args.notNull(r6, "HTTP parameters");
        if (r3 != null) goto L5;
        r3 = createSocket();
    L5:
        if (r5 == null) goto L7;
        r3.setReuseAddress(HttpConnectionParams.getSoReuseaddr(r6));
        r3.bind(r5);
    L7:
        int r7 = HttpConnectionParams.getConnectionTimeout(r6);
        r3.setSoTimeout(HttpConnectionParams.getSoTimeout(r6));     // Catch: SocketTimeoutException -> L10
        r3.connect(r4, r7);     // Catch: SocketTimeoutException -> L10
        return r3;
    L11:
        throw new ConnectTimeoutException("Connect to " + r4 + " timed out");
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SchemeSocketFactory
    public Socket createSocket(HttpParams r3) {
        return new Socket();
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    public final boolean isSecure(Socket r3) {
        return false;
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    public Socket createSocket() {
        return new Socket();
    }

    public PlainSocketFactory() {
        this.nameResolver = null;
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    @Deprecated
    public Socket connectSocket(Socket r3, String r4, int r5, InetAddress r6, int r7, HttpParams r8) throws IOException, UnknownHostException, ConnectTimeoutException {
        if (r6 != null) goto L7;
        if (r7 > 0) goto L7;
        InetSocketAddress r9 = null;
    L11:
        HostNameResolver r10 = this.nameResolver;
        if (r10 == null) goto L14;
        InetAddress r11 = r10.resolve(r4);
    L16:
        return connectSocket(r3, new InetSocketAddress(r11, r5), r9, r8);
    L14:
        r11 = InetAddress.getByName(r4);
    L7:
        if (r7 > 0) goto L10;
        r7 = 0;
    L10:
        r9 = new InetSocketAddress(r6, r7);
        goto L11
    }
}
