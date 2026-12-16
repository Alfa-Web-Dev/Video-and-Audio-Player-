package cz.msebera.android.httpclient;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface HttpServerConnection extends HttpConnection {
    void flush() throws IOException;

    void receiveRequestEntity(HttpEntityEnclosingRequest r3) throws HttpException, IOException;

    HttpRequest receiveRequestHeader() throws HttpException, IOException;

    void sendResponseEntity(HttpResponse r3) throws HttpException, IOException;

    void sendResponseHeader(HttpResponse r3) throws HttpException, IOException;
}
