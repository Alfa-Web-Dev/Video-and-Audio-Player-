package cz.msebera.android.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpClientConnection extends HttpConnection {
    void flush() throws IOException;

    boolean isResponseAvailable(int r3) throws IOException;

    void receiveResponseEntity(HttpResponse r3) throws HttpException, IOException;

    HttpResponse receiveResponseHeader() throws HttpException, IOException;

    void sendRequestEntity(HttpEntityEnclosingRequest r3) throws HttpException, IOException;

    void sendRequestHeader(HttpRequest r3) throws HttpException, IOException;
}
