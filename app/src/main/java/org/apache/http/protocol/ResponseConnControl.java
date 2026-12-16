package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class ResponseConnControl implements HttpResponseInterceptor {
    public ResponseConnControl() {
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r9, HttpContext r10) throws HttpException, IOException {
        if (r9 == null) goto L40;
        if (r10 == null) goto L38;
        int r3 = r9.getStatusLine().getStatusCode();
        if (r3 != 400) goto L7;
    L35:
        r9.setHeader("Connection", "Close");
        return;
    L7:
        if (r3 == 408) goto L35;
        if (r3 == 411) goto L35;
        if (r3 == 413) goto L35;
        if (r3 == 414) goto L35;
        if (r3 == 503) goto L35;
        if (r3 == 501) goto L35;
        HttpEntity r4 = r9.getEntity();
        if (r4 == null) goto L29;
        ProtocolVersion r5 = r9.getStatusLine().getProtocolVersion();
        if (r4.getContentLength() >= 0) goto L29;
        if (r4.isChunked() == true) goto L26;
    L27:
        r9.setHeader("Connection", "Close");
        return;
    L26:
        if (r5.lessEquals(HttpVersion.HTTP_1_0) == true) goto L27;
    L29:
        HttpRequest r11 = (HttpRequest) r10.getAttribute("http.request");
        if (r11 == null) goto L41;
        Header r12 = r11.getFirstHeader("Connection");
        if (r12 == null) goto L42;
        r9.setHeader("Connection", r12.getValue());
        return;
    L42:
        return;
    L41:
        return;
    L38:
        throw new IllegalArgumentException("HTTP context may not be null");
    L40:
        throw new IllegalArgumentException("HTTP response may not be null");
    }
}
