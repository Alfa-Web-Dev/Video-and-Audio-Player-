package org.apache.http.impl;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultHttpServerConnection extends SocketHttpServerConnection {
    public DefaultHttpServerConnection() {
    }

    @Override // org.apache.http.impl.SocketHttpServerConnection
    public void bind(Socket r3, HttpParams r4) throws IOException {
        if (r3 == null) goto L15;
        if (r4 == null) goto L13;
        assertNotOpen();
        r3.setTcpNoDelay(HttpConnectionParams.getTcpNoDelay(r4));
        r3.setSoTimeout(HttpConnectionParams.getSoTimeout(r4));
        int r5 = HttpConnectionParams.getLinger(r4);
        if (r5 < 0) goto L10;
        if (r5 <= 0) goto L8;
        boolean r6 = true;
    L9:
        r3.setSoLinger(r6, r5);
        goto L10
    L8:
        r6 = false;
    L10:
        super.bind(r3, r4);
        return;
    L13:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    L15:
        throw new IllegalArgumentException("Socket may not be null");
    }

    public String toString() {
        StringBuffer r3 = new StringBuffer();
        r3.append("[");
        if (isOpen() == false) goto L5;
        r3.append(getRemotePort());
    L6:
        r3.append("]");
        return r3.toString();
    L5:
        r3.append("closed");
        goto L6
    }
}
