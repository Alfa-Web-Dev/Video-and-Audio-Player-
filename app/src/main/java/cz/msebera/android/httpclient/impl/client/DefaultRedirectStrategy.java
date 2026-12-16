package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.CircularRedirectException;
import cz.msebera.android.httpclient.client.RedirectStrategy;
import cz.msebera.android.httpclient.client.config.RequestConfig;
import cz.msebera.android.httpclient.client.methods.HttpGet;
import cz.msebera.android.httpclient.client.methods.HttpHead;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.client.methods.RequestBuilder;
import cz.msebera.android.httpclient.client.protocol.HttpClientContext;
import cz.msebera.android.httpclient.client.utils.URIUtils;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.EnumSet;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class DefaultRedirectStrategy implements RedirectStrategy {
    public static final DefaultRedirectStrategy INSTANCE = null;

    @Deprecated
    public static final String REDIRECT_LOCATIONS = "http.protocol.redirect-locations";
    private static final String[] REDIRECT_METHODS = null;
    public HttpClientAndroidLog log;

    static {
        INSTANCE = new DefaultRedirectStrategy();
        REDIRECT_METHODS = new String[]{"GET", "HEAD"};
    }

    public DefaultRedirectStrategy() {
        this.log = new HttpClientAndroidLog(getClass());
    }

    protected URI createLocationURI(String r5) throws ProtocolException {
        return new URI(r5);
    L4:
        e = move-exception;
        throw new ProtocolException("Invalid redirect URI: " + r5, e);
    }

    public URI getLocationURI(HttpRequest r6, HttpResponse r7, HttpContext r8) throws ProtocolException {
        Args.notNull(r6, "HTTP request");
        Args.notNull(r7, "HTTP response");
        Args.notNull(r8, "HTTP context");
        HttpClientContext r3 = HttpClientContext.adapt(r8);
        Header r4 = r7.getFirstHeader("location");
        if (r4 == null) goto L39;
        String r9 = r4.getValue();
        if (this.log.isDebugEnabled() == false) goto L7;
        this.log.debug("Redirect requested to location '" + r9 + "'");
    L7:
        RequestConfig r5 = r3.getRequestConfig();
        URI r10 = createLocationURI(r9);
    L11:
        e = move-exception;
        throw new ProtocolException(e.getMessage(), e);
    L9:
        if (r5.isNormalizeUri() == false) goto L14;
        r10 = URIUtils.normalizeSyntax(r10);     // Catch: URISyntaxException -> L11
    L14:
        if (r10.isAbsolute() == false) goto L16;
    L24:
        RedirectLocations r11 = (RedirectLocations) r3.getAttribute("http.protocol.redirect-locations");
        if (r11 != null) goto L28;
        r11 = new RedirectLocations();
        r8.setAttribute("http.protocol.redirect-locations", r11);
    L28:
        if (r5.isCircularRedirectsAllowed() == false) goto L30;
    L34:
        r11.add(r10);
        return r10;
    L30:
        if (r11.contains(r10) == false) goto L34;
        throw new CircularRedirectException("Circular redirect to '" + r10 + "'");
    L16:
        if (r5.isRelativeRedirectsAllowed() == false) goto L23;
        HttpHost r12 = r3.getTargetHost();     // Catch: URISyntaxException -> L11
        Asserts.notNull(r12, "Target host");     // Catch: URISyntaxException -> L11
        URI r13 = new URI(r6.getRequestLine().getUri());     // Catch: URISyntaxException -> L11
        if (r5.isNormalizeUri() == false) goto L20;
        EnumSet<URIUtils.UriFlag> r14 = URIUtils.NORMALIZE;     // Catch: URISyntaxException -> L11
    L21:
        r10 = URIUtils.resolve(URIUtils.rewriteURI(r13, r12, r14), r10);     // Catch: URISyntaxException -> L11
        goto L24
    L20:
        r14 = URIUtils.NO_FLAGS;     // Catch: URISyntaxException -> L11
        goto L21
    L23:
        throw new ProtocolException("Relative redirect location '" + r10 + "' not allowed");     // Catch: URISyntaxException -> L11
    L39:
        throw new ProtocolException("Received redirect response " + r7.getStatusLine() + " but no location header");
    }

    @Override // cz.msebera.android.httpclient.client.RedirectStrategy
    public HttpUriRequest getRedirect(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException {
        URI r6 = getLocationURI(r3, r4, r5);
        String r7 = r3.getRequestLine().getMethod();
        if (r7.equalsIgnoreCase("HEAD") == false) goto L7;
        return new HttpHead(r6);
    L7:
        if (r7.equalsIgnoreCase("GET") == false) goto L11;
        return new HttpGet(r6);
    L11:
        if (r4.getStatusLine().getStatusCode() != 307) goto L15;
        return RequestBuilder.copy(r3).setUri(r6).build();
    L15:
        return new HttpGet(r6);
    }

    protected boolean isRedirectable(String r6) {
        String[] r3 = REDIRECT_METHODS;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (r3[r5].equalsIgnoreCase(r6) == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // cz.msebera.android.httpclient.client.RedirectStrategy
    public boolean isRedirected(HttpRequest r3, HttpResponse r4, HttpContext r5) throws ProtocolException {
        Args.notNull(r3, "HTTP request");
        Args.notNull(r4, "HTTP response");
        int r6 = r4.getStatusLine().getStatusCode();
        String r7 = r3.getRequestLine().getMethod();
        Header r8 = r4.getFirstHeader("location");
        if (r6 == 307) goto L14;
        switch(r6) {
            case 301: goto L14;
            case 302: goto L9;
            case 303: goto L7;
            default: goto L6;
        };
    L6:
        return false;
    L7:
        return true;
    L9:
        if (isRedirectable(r7) == false) goto L12;
        if (r8 == null) goto L12;
        return true;
    L12:
        return false;
    L14:
        return isRedirectable(r7);
    }
}
