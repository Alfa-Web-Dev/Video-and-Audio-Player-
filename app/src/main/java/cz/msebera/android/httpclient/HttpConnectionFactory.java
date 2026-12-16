package cz.msebera.android.httpclient;

import cz.msebera.android.httpclient.HttpConnection;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpConnectionFactory<T extends HttpConnection> {
    T createConnection(Socket r3) throws IOException;
}
