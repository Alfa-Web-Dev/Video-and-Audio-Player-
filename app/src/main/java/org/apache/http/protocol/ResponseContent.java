package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class ResponseContent implements HttpResponseInterceptor {
    public ResponseContent() {
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r8, HttpContext r9) throws HttpException, IOException {
        if (r8 == null) goto L41;
        if (r8.containsHeader("Transfer-Encoding") == true) goto L39;
        if (r8.containsHeader("Content-Length") == true) goto L37;
        ProtocolVersion r3 = r8.getStatusLine().getProtocolVersion();
        HttpEntity r4 = r8.getEntity();
        if (r4 == null) goto L28;
        long r5 = r4.getContentLength();
        if (r4.isChunked() == false) goto L15;
        if (r3.lessEquals(HttpVersion.HTTP_1_0) == true) goto L15;
        r8.addHeader("Transfer-Encoding", "chunked");
    L18:
        if (r4.getContentType() == null) goto L23;
        if (r8.containsHeader("Content-Type") == true) goto L23;
        r8.addHeader(r4.getContentType());
    L23:
        if (r4.getContentEncoding() != null) goto L25;
        return;
    L25:
        if (r8.containsHeader("Content-Encoding") == true) goto L43;
        r8.addHeader(r4.getContentEncoding());
        return;
    L43:
        return;
    L15:
        if (r5 < 0) goto L18;
        r8.addHeader("Content-Length", Long.toString(r4.getContentLength()));
        goto L18
    L28:
        int r10 = r8.getStatusLine().getStatusCode();
        if (r10 != 204) goto L31;
        return;
    L31:
        if (r10 != 304) goto L33;
        return;
    L33:
        if (r10 == 205) goto L46;
        r8.addHeader("Content-Length", "0");
        return;
    L46:
        return;
    L37:
        throw new ProtocolException("Content-Length header already present");
    L39:
        throw new ProtocolException("Transfer-encoding header already present");
    L41:
        throw new IllegalArgumentException("HTTP response may not be null");
    }
}
