package cz.msebera.android.httpclient.protocol;

import cz.msebera.android.httpclient.HttpConnection;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
public class HttpCoreContext implements HttpContext {
    public static final String HTTP_CONNECTION = "http.connection";
    public static final String HTTP_REQUEST = "http.request";
    public static final String HTTP_REQ_SENT = "http.request_sent";
    public static final String HTTP_RESPONSE = "http.response";
    public static final String HTTP_TARGET_HOST = "http.target_host";
    private final HttpContext context;

    public HttpCoreContext(HttpContext r3) {
        this.context = r3;
    }

    public static HttpCoreContext adapt(HttpContext r3) {
        Args.notNull(r3, "HTTP context");
        if ((r3 instanceof HttpCoreContext) == false) goto L7;
        return (HttpCoreContext) r3;
    L7:
        return new HttpCoreContext(r3);
    }

    public static HttpCoreContext create() {
        return new HttpCoreContext(new BasicHttpContext());
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public Object getAttribute(String r3) {
        return this.context.getAttribute(r3);
    }

    public <T extends HttpConnection> T getConnection(Class<T> r3) {
        return (T) getAttribute("http.connection", r3);
    }

    public HttpRequest getRequest() {
        return (HttpRequest) getAttribute("http.request", HttpRequest.class);
    }

    public HttpResponse getResponse() {
        return (HttpResponse) getAttribute("http.response", HttpResponse.class);
    }

    public HttpHost getTargetHost() {
        return (HttpHost) getAttribute("http.target_host", HttpHost.class);
    }

    public boolean isRequestSent() {
        Boolean r3 = (Boolean) getAttribute("http.request_sent", Boolean.class);
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.booleanValue() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public Object removeAttribute(String r3) {
        return this.context.removeAttribute(r3);
    }

    @Override // cz.msebera.android.httpclient.protocol.HttpContext
    public void setAttribute(String r3, Object r4) {
        this.context.setAttribute(r3, r4);
    }

    public void setTargetHost(HttpHost r3) {
        setAttribute("http.target_host", r3);
    }

    public <T> T getAttribute(String r3, Class<T> r4) {
        Args.notNull(r4, "Attribute class");
        Object r5 = getAttribute(r3);
        if (r5 != null) goto L7;
        return null;
    L7:
        return r4.cast(r5);
    }

    public HttpConnection getConnection() {
        return (HttpConnection) getAttribute("http.connection", HttpConnection.class);
    }

    public HttpCoreContext() {
        this.context = new BasicHttpContext();
    }
}
