package cz.msebera.android.httpclient.conn;

import cz.msebera.android.httpclient.HttpConnection;
import cz.msebera.android.httpclient.config.ConnectionConfig;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpConnectionFactory<T, C extends HttpConnection> {
    C create(T r3, ConnectionConfig r4);
}
