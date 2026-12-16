package org.apache.http.conn;

import java.io.IOException;
import java.net.InetAddress;
import org.apache.http.HttpHost;
import org.apache.http.params.HttpParams;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public interface ClientConnectionOperator {
    OperatedClientConnection createConnection();

    void openConnection(OperatedClientConnection r3, HttpHost r4, InetAddress r5, HttpContext r6, HttpParams r7) throws IOException;

    void updateSecureConnection(OperatedClientConnection r3, HttpHost r4, HttpContext r5, HttpParams r6) throws IOException;
}
