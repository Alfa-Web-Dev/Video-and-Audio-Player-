package cz.msebera.android.httpclient.conn.socket;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnectionSocketFactory {
    Socket connectSocket(int r3, Socket r4, HttpHost r5, InetSocketAddress r6, InetSocketAddress r7, HttpContext r8) throws IOException;

    Socket createSocket(HttpContext r3) throws IOException;
}
