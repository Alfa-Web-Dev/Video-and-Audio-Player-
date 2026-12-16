package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.config.SocketConfig;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.net.InetSocketAddress;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpClientConnectionOperator {
    void connect(ManagedHttpClientConnection r3, HttpHost r4, InetSocketAddress r5, int r6, SocketConfig r7, HttpContext r8) throws IOException;

    void upgrade(ManagedHttpClientConnection r3, HttpHost r4, HttpContext r5) throws IOException;
}
