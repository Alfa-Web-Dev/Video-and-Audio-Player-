package org.apache.http.protocol;

import java.io.IOException;
import java.net.InetAddress;
import org.apache.http.HttpConnection;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpInetConnection;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.HttpVersion;
import org.apache.http.ProtocolException;
import org.apache.http.ProtocolVersion;

/* JADX INFO: loaded from: classes7.dex */
public class RequestTargetHost implements HttpRequestInterceptor {
    public RequestTargetHost() {
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r5, HttpContext r6) throws HttpException, IOException {
        if (r5 == null) goto L29;
        if (r6 == null) goto L27;
        ProtocolVersion r3 = r5.getRequestLine().getProtocolVersion();
        if (r5.getRequestLine().getMethod().equalsIgnoreCase("CONNECT") == false) goto L10;
        if (r3.lessEquals(HttpVersion.HTTP_1_0) == false) goto L10;
        return;
    L10:
        if (r5.containsHeader("Host") == true) goto L30;
        HttpHost r4 = (HttpHost) r6.getAttribute("http.target_host");
        if (r4 != null) goto L24;
        HttpConnection r7 = (HttpConnection) r6.getAttribute("http.connection");
        if ((r7 instanceof HttpInetConnection) == false) goto L18;
        HttpInetConnection r8 = (HttpInetConnection) r7;
        InetAddress r9 = r8.getRemoteAddress();
        int r10 = r8.getRemotePort();
        if (r9 == null) goto L18;
        r4 = new HttpHost(r9.getHostName(), r10);
    L18:
        if (r4 != null) goto L24;
        if (r3.lessEquals(HttpVersion.HTTP_1_0) == false) goto L23;
        return;
    L23:
        throw new ProtocolException("Target host missing");
    L24:
        r5.addHeader("Host", r4.toHostString());
        return;
    L30:
        return;
    L27:
        throw new IllegalArgumentException("HTTP context may not be null");
    L29:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
