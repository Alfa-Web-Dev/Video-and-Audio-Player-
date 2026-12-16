package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public interface ClientConnectionOperator {
    OperatedClientConnection createConnection();

    void openConnection(OperatedClientConnection r3, HttpHost r4, InetAddress r5, HttpContext r6, HttpParams r7) throws IOException;

    void updateSecureConnection(OperatedClientConnection r3, HttpHost r4, HttpContext r5, HttpParams r6) throws IOException;
}
