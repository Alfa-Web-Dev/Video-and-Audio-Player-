package org.apache.http.impl.client;

import java.net.URI;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolException;
import org.apache.http.annotation.Immutable;
import org.apache.http.client.RedirectHandler;
import org.apache.http.client.RedirectStrategy;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpHead;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@Immutable
class DefaultRedirectStrategyAdaptor implements RedirectStrategy {
    private final RedirectHandler handler;

    @Deprecated
    public DefaultRedirectStrategyAdaptor(RedirectHandler r3) {
        this.handler = r3;
    }

    @Override // org.apache.http.client.RedirectStrategy
    public HttpUriRequest getRedirect(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException {
        URI r6 = this.handler.getLocationURI(r4, r5);
        if (r3.getRequestLine().getMethod().equalsIgnoreCase("HEAD") == false) goto L7;
        return new HttpHead(r6);
    L7:
        return new HttpGet(r6);
    }

    @Override // org.apache.http.client.RedirectStrategy
    public boolean isRedirected(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException {
        return this.handler.isRedirectRequested(r4, r5);
    }
}
