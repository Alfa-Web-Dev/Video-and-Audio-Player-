package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.scheme.SocketFactory;
import cz.msebera.android.httpclient.params.HttpConnectionParams;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public final class MultihomePlainSocketFactory implements SocketFactory {
    private static final MultihomePlainSocketFactory DEFAULT_FACTORY = null;

    static {
        DEFAULT_FACTORY = new MultihomePlainSocketFactory();
    }

    private MultihomePlainSocketFactory() {
    }

    public static MultihomePlainSocketFactory getSocketFactory() {
        return DEFAULT_FACTORY;
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    public Socket connectSocket(Socket r3, String r4, int r5, InetAddress r6, int r7, HttpParams r8) throws IOException {
        Args.notNull(r4, "Target host");
        Args.notNull(r8, "HTTP parameters");
        if (r3 != null) goto L5;
        r3 = createSocket();
    L5:
        if (r6 != null) goto L8;
        if (r7 > 0) goto L8;
    L12:
        int r9 = HttpConnectionParams.getConnectionTimeout(r8);
        InetAddress[] r10 = InetAddress.getAllByName(r4);
        ArrayList r11 = new ArrayList(r10.length);
        r11.addAll(Arrays.asList(r10));
        Collections.shuffle(r11);
        Iterator r12 = r11.iterator();
        IOException r13 = null;
    L14:
        if (r12.hasNext() == false) goto L22;
        InetAddress r14 = (InetAddress) r12.next();
        r3.connect(new InetSocketAddress(r14, r5), r9);     // Catch: IOException -> L18 SocketTimeoutException -> L20
    L18:
        e = move-exception;
        r13 = e;
        r3 = new Socket();
    L21:
        throw new ConnectTimeoutException("Connect to " + r14 + " timed out");
    L22:
        if (r13 != null) goto L24;
        return r3;
    L24:
        throw r13;
    L8:
        if (r7 > 0) goto L11;
        r7 = 0;
    L11:
        r3.bind(new InetSocketAddress(r6, r7));
        goto L12
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    public Socket createSocket() {
        return new Socket();
    }

    @Override // cz.msebera.android.httpclient.conn.scheme.SocketFactory
    public final boolean isSecure(Socket r3) throws IllegalArgumentException {
        Args.notNull(r3, "Socket");
        Asserts.check(!r3.isClosed(), "Socket is closed");
        return false;
    }
}
