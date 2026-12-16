package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RequestAcceptEncoding implements HttpRequestInterceptor {
    public RequestAcceptEncoding() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        r3.addHeader("Accept-Encoding", "gzip,deflate");
    }
}
