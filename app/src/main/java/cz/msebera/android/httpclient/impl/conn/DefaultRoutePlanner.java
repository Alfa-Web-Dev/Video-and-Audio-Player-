package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.ProtocolException;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.config.RequestConfig;
import cz.msebera.android.httpclient.client.protocol.HttpClientContext;
import cz.msebera.android.httpclient.conn.SchemePortResolver;
import cz.msebera.android.httpclient.conn.UnsupportedSchemeException;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.conn.routing.HttpRoutePlanner;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class DefaultRoutePlanner implements HttpRoutePlanner {
    private final SchemePortResolver schemePortResolver;

    public DefaultRoutePlanner(SchemePortResolver r3) {
        if (r3 != null) goto L6;
        r3 = DefaultSchemePortResolver.INSTANCE;
    L6:
        this.schemePortResolver = r3;
    }

    protected HttpHost determineProxy(HttpHost r3, HttpRequest r4, HttpContext r5) throws HttpException {
        return null;
    }

    @Override // cz.msebera.android.httpclient.conn.routing.HttpRoutePlanner
    public HttpRoute determineRoute(HttpHost r4, HttpRequest r5, HttpContext r6) throws HttpException {
        Args.notNull(r5, "Request");
        if (r4 == null) goto L21;
        RequestConfig r3 = HttpClientContext.adapt(r6).getRequestConfig();
        InetAddress r7 = r3.getLocalAddress();
        HttpHost r8 = r3.getProxy();
        if (r8 != null) goto L8;
        r8 = determineProxy(r4, r5, r6);
    L8:
        if (r4.getPort() <= 0) goto L22;
    L14:
        boolean r9 = r4.getSchemeName().equalsIgnoreCase("https");
        if (r8 != null) goto L19;
        return new HttpRoute(r4, r7, r9);
    L19:
        return new HttpRoute(r4, r7, r8, r9);
    L22:
        r4 = new HttpHost(r4.getHostName(), this.schemePortResolver.resolve(r4), r4.getSchemeName());     // Catch: UnsupportedSchemeException -> L11
    L11:
        e = move-exception;
        throw new HttpException(e.getMessage());
    L21:
        throw new ProtocolException("Target host is not specified");
    }
}
