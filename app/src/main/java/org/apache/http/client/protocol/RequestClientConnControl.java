package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.conn.HttpRoutedConnection;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RequestClientConnControl implements HttpRequestInterceptor {
    private static final String PROXY_CONN_DIRECTIVE = "Proxy-Connection";
    private final Log log;

    public RequestClientConnControl() {
        this.log = LogFactory.getLog(getClass());
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r5, HttpContext r6) throws HttpException, IOException {
        if (r5 == null) goto L27;
        if (r5.getRequestLine().getMethod().equalsIgnoreCase("CONNECT") == false) goto L7;
        r5.setHeader(PROXY_CONN_DIRECTIVE, "Keep-Alive");
        return;
    L7:
        HttpRoutedConnection r7 = (HttpRoutedConnection) r6.getAttribute("http.connection");
        if (r7 != null) goto L11;
        this.log.debug("HTTP connection not set in the context");
        return;
    L11:
        HttpRoute r8 = r7.getRoute();
        if (r8.getHopCount() == 1) goto L16;
        if (r8.isTunnelled() == true) goto L16;
    L19:
        if (r8.getHopCount() == 2) goto L21;
        return;
    L21:
        if (r8.isTunnelled() == false) goto L23;
        return;
    L23:
        if (r5.containsHeader(PROXY_CONN_DIRECTIVE) == true) goto L30;
        r5.addHeader(PROXY_CONN_DIRECTIVE, "Keep-Alive");
        return;
    L30:
        return;
    L16:
        if (r5.containsHeader("Connection") == true) goto L19;
        r5.addHeader("Connection", "Keep-Alive");
        goto L19
    L27:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
