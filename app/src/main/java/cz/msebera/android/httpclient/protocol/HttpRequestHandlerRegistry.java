package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
@Deprecated
public class HttpRequestHandlerRegistry implements HttpRequestHandlerResolver {
    private final UriPatternMatcher<HttpRequestHandler> matcher;

    public HttpRequestHandlerRegistry() {
        this.matcher = new UriPatternMatcher();
    }

    public Map<String, HttpRequestHandler> getHandlers() {
        return this.matcher.getObjects();
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestHandlerResolver
    public HttpRequestHandler lookup(String r3) {
        return this.matcher.lookup(r3);
    }

    public void register(String r3, HttpRequestHandler r4) {
        Args.notNull(r3, "URI request pattern");
        Args.notNull(r4, "Request handler");
        this.matcher.register(r3, r4);
    }

    public void setHandlers(Map<String, HttpRequestHandler> r3) {
        this.matcher.setObjects(r3);
    }

    public void unregister(String r3) {
        this.matcher.unregister(r3);
    }
}
