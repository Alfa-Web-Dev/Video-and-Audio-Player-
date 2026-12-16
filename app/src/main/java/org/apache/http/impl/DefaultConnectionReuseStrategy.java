package org.apache.http.impl;

import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HeaderIterator;
import org.apache.http.HttpConnection;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.ParseException;
import org.apache.http.ProtocolVersion;
import org.apache.http.TokenIterator;
import org.apache.http.message.BasicTokenIterator;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultConnectionReuseStrategy implements ConnectionReuseStrategy {
    public DefaultConnectionReuseStrategy() {
    }

    protected TokenIterator createTokenIterator(HeaderIterator r3) {
        return new BasicTokenIterator(r3);
    }

    @Override // org.apache.http.ConnectionReuseStrategy
    public boolean keepAlive(HttpResponse r7, HttpContext r8) {
        if (r7 == null) goto L40;
        if (r8 == null) goto L38;
        HttpConnection r9 = (HttpConnection) r8.getAttribute("http.connection");
        if (r9 != null) goto L7;
    L9:
        HttpEntity r10 = r7.getEntity();
        ProtocolVersion r3 = r7.getStatusLine().getProtocolVersion();
        if (r10 != null) goto L12;
    L18:
        HeaderIterator r11 = r7.headerIterator("Connection");
        if (r11.hasNext() == true) goto L22;
        r11 = r7.headerIterator("Proxy-Connection");
    L22:
        if (r11.hasNext() == false) goto L36;
        TokenIterator r12 = createTokenIterator(r11);     // Catch: ParseException -> L34
        boolean r13 = false;
    L25:
        if (r12.hasNext() == false) goto L32;
        String r4 = r12.nextToken();     // Catch: ParseException -> L34
        if ("Close".equalsIgnoreCase(r4) == true) goto L28;
        if ("Keep-Alive".equalsIgnoreCase(r4) == false) goto L25;
        r13 = true;
        goto L25
    L28:
        return false;
    L32:
        if (r13 == false) goto L36;
        return true;
    L34:
        return false;
    L36:
        return !r3.lessEquals(HttpVersion.HTTP_1_0);
    L12:
        if (r10.getContentLength() >= 0) goto L18;
        if (r10.isChunked() == true) goto L16;
    L17:
        return false;
    L16:
        if (r3.lessEquals(HttpVersion.HTTP_1_0) == false) goto L18;
    L7:
        if (r9.isOpen() == true) goto L9;
        return false;
    L38:
        throw new IllegalArgumentException("HTTP context may not be null.");
    L40:
        throw new IllegalArgumentException("HTTP response may not be null.");
    }
}
