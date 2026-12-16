package org.apache.http.impl.client;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.HttpRequest;
import org.apache.http.annotation.Immutable;
import org.apache.http.client.HttpRequestRetryHandler;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class DefaultHttpRequestRetryHandler implements HttpRequestRetryHandler {
    private final boolean requestSentRetryEnabled;
    private final int retryCount;

    public DefaultHttpRequestRetryHandler(int r3, boolean r4) {
        this.retryCount = r3;
        this.requestSentRetryEnabled = r4;
    }

    private boolean handleAsIdempotent(HttpRequest r3) {
        return !(r3 instanceof HttpEntityEnclosingRequest);
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public boolean isRequestSentRetryEnabled() {
        return this.requestSentRetryEnabled;
    }

    @Override // org.apache.http.client.HttpRequestRetryHandler
    public boolean retryRequest(IOException r3, int r4, HttpContext r5) {
        if (r3 == null) goto L34;
        if (r5 == null) goto L32;
        if (r4 <= this.retryCount) goto L8;
        return false;
    L8:
        if ((r3 instanceof InterruptedIOException) == false) goto L11;
        return false;
    L11:
        if ((r3 instanceof UnknownHostException) == false) goto L14;
        return false;
    L14:
        if ((r3 instanceof ConnectException) == false) goto L17;
        return false;
    L17:
        if ((r3 instanceof SSLException) == false) goto L20;
        return false;
    L20:
        if (handleAsIdempotent((HttpRequest) r5.getAttribute("http.request")) == false) goto L22;
        return true;
    L22:
        Boolean r6 = (Boolean) r5.getAttribute("http.request_sent");
        if (r6 != null) goto L25;
    L30:
        return true;
    L25:
        if (r6.booleanValue() == false) goto L30;
        if (this.requestSentRetryEnabled == true) goto L30;
        return false;
    L32:
        throw new IllegalArgumentException("HTTP context may not be null");
    L34:
        throw new IllegalArgumentException("Exception parameter may not be null");
    }

    public DefaultHttpRequestRetryHandler() {
        this(3, false);
    }
}
