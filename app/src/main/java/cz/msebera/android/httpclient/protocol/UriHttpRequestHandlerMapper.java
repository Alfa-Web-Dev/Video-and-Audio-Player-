package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
public class UriHttpRequestHandlerMapper implements HttpRequestHandlerMapper {
    private final UriPatternMatcher<HttpRequestHandler> matcher;

    protected UriHttpRequestHandlerMapper(UriPatternMatcher<HttpRequestHandler> r3) {
        this.matcher = (UriPatternMatcher) Args.notNull(r3, "Pattern matcher");
    }

    protected String getRequestPath(HttpRequest r4) {
        String r5 = r4.getRequestLine().getUri();
        int r3 = r5.indexOf(63);
        if (r3 != (-1)) goto L5;
        int r6 = r5.indexOf(35);
        if (r6 != (-1)) goto L9;
        return r5;
    L9:
        return r5.substring(0, r6);
    L5:
        return r5.substring(0, r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpRequestHandlerMapper
    public HttpRequestHandler lookup(HttpRequest r3) {
        Args.notNull(r3, "HTTP request");
        return this.matcher.lookup(getRequestPath(r3));
    }

    public void register(String r3, HttpRequestHandler r4) {
        Args.notNull(r3, "Pattern");
        Args.notNull(r4, "Handler");
        this.matcher.register(r3, r4);
    }

    public void unregister(String r3) {
        this.matcher.unregister(r3);
    }

    public UriHttpRequestHandlerMapper() {
        this(new UriPatternMatcher());
    }
}
