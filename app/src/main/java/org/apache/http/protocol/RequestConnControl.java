package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public class RequestConnControl implements HttpRequestInterceptor {
    public RequestConnControl() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        if (r3 == null) goto L11;
        if (r3.getRequestLine().getMethod().equalsIgnoreCase("CONNECT") == false) goto L7;
        return;
    L7:
        if (r3.containsHeader("Connection") == true) goto L12;
        r3.addHeader("Connection", "Keep-Alive");
        return;
    L12:
        return;
    L11:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
