package org.apache.http.conn;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import org.apache.http.annotation.Immutable;
import org.apache.http.conn.scheme.SocketFactory;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@Immutable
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

    @Override // org.apache.http.conn.scheme.SocketFactory
    public Socket connectSocket(Socket r3, String r4, int r5, InetAddress r6, int r7, HttpParams r8) throws IOException {
        if (r4 == null) goto L27;
        if (r8 == null) goto L25;
        if (r3 != null) goto L6;
        r3 = createSocket();
    L6:
        if (r6 != null) goto L8;
        if (r7 > 0) goto L8;
    L11:
        int r9 = HttpConnectionParams.getConnectionTimeout(r8);
        InetAddress[] r10 = InetAddress.getAllByName(r4);
        ArrayList r11 = new ArrayList(r10.length);
        r11.addAll(Arrays.asList(r10));
        Collections.shuffle(r11);
        Iterator r12 = r11.iterator();
        IOException r13 = null;
    L13:
        if (r12.hasNext() == false) goto L21;
        InetAddress r14 = (InetAddress) r12.next();
        r3.connect(new InetSocketAddress(r14, r5), r9);     // Catch: IOException -> L17 SocketTimeoutException -> L19
    L17:
        e = move-exception;
        r13 = e;
        r3 = new Socket();
    L20:
        throw new ConnectTimeoutException("Connect to " + r14 + " timed out");
    L21:
        if (r13 != null) goto L23;
        return r3;
    L23:
        throw r13;
    L8:
        if (r7 >= 0) goto L10;
        r7 = 0;
    L10:
        r3.bind(new InetSocketAddress(r6, r7));
        goto L11
    L25:
        throw new IllegalArgumentException("Parameters may not be null.");
    L27:
        throw new IllegalArgumentException("Target host may not be null.");
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() {
        return new Socket();
    }

    @Override // org.apache.http.conn.scheme.SocketFactory
    public final boolean isSecure(Socket r3) throws IllegalArgumentException {
        if (r3 == null) goto L14;
        if (r3.getClass() != Socket.class) goto L12;
        if (r3.isClosed() == true) goto L10;
        return false;
    L10:
        throw new IllegalArgumentException("Socket is closed.");
    L12:
        throw new IllegalArgumentException("Socket not created by this factory.");
    L14:
        throw new IllegalArgumentException("Socket may not be null.");
    }
}
