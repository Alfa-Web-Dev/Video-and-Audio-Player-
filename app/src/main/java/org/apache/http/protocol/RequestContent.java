package org.apache.http.protocol;

import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class RequestContent implements HttpRequestInterceptor {
    public RequestContent() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r8, HttpContext r9) throws HttpException, IOException {
        if (r8 == null) goto L41;
        if ((r8 instanceof HttpEntityEnclosingRequest) == true) goto L6;
        return;
    L6:
        if (r8.containsHeader("Transfer-Encoding") == true) goto L38;
        if (r8.containsHeader("Content-Length") == true) goto L36;
        ProtocolVersion r3 = r8.getRequestLine().getProtocolVersion();
        HttpEntity r4 = ((HttpEntityEnclosingRequest) r8).getEntity();
        if (r4 != null) goto L14;
        r8.addHeader("Content-Length", "0");
        return;
    L14:
        if (r4.isChunked() == true) goto L20;
        if (r4.getContentLength() < 0) goto L20;
        r8.addHeader("Content-Length", Long.toString(r4.getContentLength()));
    L23:
        if (r4.getContentType() == null) goto L28;
        if (r8.containsHeader("Content-Type") == true) goto L28;
        r8.addHeader(r4.getContentType());
    L28:
        if (r4.getContentEncoding() != null) goto L30;
        return;
    L30:
        if (r8.containsHeader("Content-Encoding") == true) goto L43;
        r8.addHeader(r4.getContentEncoding());
        return;
    L43:
        return;
    L20:
        if (r3.lessEquals(HttpVersion.HTTP_1_0) == true) goto L33;
        r8.addHeader("Transfer-Encoding", "chunked");
        goto L23
    L33:
        StringBuffer r10 = new StringBuffer();
        r10.append("Chunked transfer encoding not allowed for ");
        r10.append(r3);
        throw new ProtocolException(r10.toString());
    L36:
        throw new ProtocolException("Content-Length header already present");
    L38:
        throw new ProtocolException("Transfer-encoding header already present");
    L41:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
