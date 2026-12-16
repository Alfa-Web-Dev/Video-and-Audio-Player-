package org.apache.http.client.protocol;

import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RequestDefaultHeaders implements HttpRequestInterceptor {
    public RequestDefaultHeaders() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r3, HttpContext r4) throws HttpException, IOException {
        if (r3 == null) goto L14;
        if (r3.getRequestLine().getMethod().equalsIgnoreCase("CONNECT") == true) goto L16;
        Collection r5 = (Collection) r3.getParams().getParameter("http.default-headers");
        if (r5 == null) goto L12;
        Iterator r6 = r5.iterator();
    L10:
        if (r6.hasNext() == false) goto L17;
        r3.addHeader((Header) r6.next());
        goto L10
    L17:
        return;
    L12:
        return;
    L16:
        return;
    L14:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
