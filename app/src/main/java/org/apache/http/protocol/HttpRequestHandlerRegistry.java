package org.apache.http.protocol;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class HttpRequestHandlerRegistry implements HttpRequestHandlerResolver {
    private final UriPatternMatcher matcher;

    public HttpRequestHandlerRegistry() {
        this.matcher = new UriPatternMatcher();
    }

    @Override // org.apache.http.protocol.HttpRequestHandlerResolver
    public HttpRequestHandler lookup(String r3) {
        return (HttpRequestHandler) this.matcher.lookup(r3);
    }

    protected boolean matchUriRequestPattern(String r3, String r4) {
        return this.matcher.matchUriRequestPattern(r3, r4);
    }

    public void register(String r3, HttpRequestHandler r4) {
        if (r3 == null) goto L9;
        if (r4 == null) goto L7;
        this.matcher.register(r3, r4);
        return;
    L7:
        throw new IllegalArgumentException("Request handler may not be null");
    L9:
        throw new IllegalArgumentException("URI request pattern may not be null");
    }

    public void setHandlers(Map r3) {
        this.matcher.setObjects(r3);
    }

    public void unregister(String r3) {
        this.matcher.unregister(r3);
    }
}
