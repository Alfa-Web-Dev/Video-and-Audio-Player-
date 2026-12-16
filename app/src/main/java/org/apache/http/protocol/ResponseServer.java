package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;

/* JADX INFO: loaded from: classes7.dex */
public class ResponseServer implements HttpResponseInterceptor {
    public ResponseServer() {
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r3, HttpContext r4) throws HttpException, IOException {
        if (r3 == null) goto L10;
        if (r3.containsHeader("Server") == true) goto L11;
        String r5 = (String) r3.getParams().getParameter("http.origin-server");
        if (r5 == null) goto L12;
        r3.addHeader("Server", r5);
        return;
    L12:
        return;
    L11:
        return;
    L10:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
