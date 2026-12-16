package cz.msebera.android.httpclient.conn.socket;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class PlainConnectionSocketFactory implements ConnectionSocketFactory {
    public static final PlainConnectionSocketFactory INSTANCE = null;

    static {
        INSTANCE = new PlainConnectionSocketFactory();
    }

    public PlainConnectionSocketFactory() {
    }

    public static PlainConnectionSocketFactory getSocketFactory() {
        return INSTANCE;
    }

    @Override // cz.msebera.android.httpclient.conn.socket.ConnectionSocketFactory
    public Socket connectSocket(int r3, Socket r4, HttpHost r5, InetSocketAddress r6, InetSocketAddress r7, HttpContext r8) throws IOException {
        if (r4 != null) goto L5;
        r4 = createSocket(r8);
    L5:
        if (r7 == null) goto L15;
        r4.bind(r7);
    L15:
        r4.connect(r6, r3);     // Catch: IOException -> L9
        return r4;
    L9:
        e = move-exception;
        r4.close();     // Catch: IOException -> L12
    L11:
        throw e;
    }

    @Override // cz.msebera.android.httpclient.conn.socket.ConnectionSocketFactory
    public Socket createSocket(HttpContext r3) throws IOException {
        return new Socket();
    }
}
