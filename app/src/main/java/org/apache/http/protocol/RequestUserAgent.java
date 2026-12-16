package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.params.HttpProtocolParams;

/* JADX INFO: loaded from: classes7.dex */
public class RequestUserAgent implements HttpRequestInterceptor {
    public RequestUserAgent() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        if (r3 == null) goto L10;
        if (r3.containsHeader("User-Agent") == true) goto L11;
        String r5 = HttpProtocolParams.getUserAgent(r3.getParams());
        if (r5 == null) goto L12;
        r3.addHeader("User-Agent", r5);
        return;
    L12:
        return;
    L11:
        return;
    L10:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
