package cz.msebera.android.httpclient.conn.params;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public class ConnRouteParams implements ConnRoutePNames {
    public static final HttpHost NO_HOST = null;
    public static final HttpRoute NO_ROUTE = null;

    static {
        HttpHost r3 = new HttpHost("127.0.0.255", 0, "no-host");
        NO_HOST = r3;
        NO_ROUTE = new HttpRoute(r3);
    }

    private ConnRouteParams() {
    }

    public static HttpHost getDefaultProxy(HttpParams r3) {
        Args.notNull(r3, "Parameters");
        HttpHost r4 = (HttpHost) r3.getParameter("http.route.default-proxy");
        if (r4 != null) goto L5;
        return r4;
    L5:
        if (NO_HOST.equals(r4) == false) goto L9;
        return null;
    L9:
        return r4;
    }

    public static HttpRoute getForcedRoute(HttpParams r3) {
        Args.notNull(r3, "Parameters");
        HttpRoute r4 = (HttpRoute) r3.getParameter("http.route.forced-route");
        if (r4 != null) goto L5;
        return r4;
    L5:
        if (NO_ROUTE.equals(r4) == false) goto L9;
        return null;
    L9:
        return r4;
    }

    public static InetAddress getLocalAddress(HttpParams r3) {
        Args.notNull(r3, "Parameters");
        return (InetAddress) r3.getParameter("http.route.local-address");
    }

    public static void setDefaultProxy(HttpParams r3, HttpHost r4) {
        Args.notNull(r3, "Parameters");
        r3.setParameter("http.route.default-proxy", r4);
    }

    public static void setForcedRoute(HttpParams r3, HttpRoute r4) {
        Args.notNull(r3, "Parameters");
        r3.setParameter("http.route.forced-route", r4);
    }

    public static void setLocalAddress(HttpParams r3, InetAddress r4) {
        Args.notNull(r3, "Parameters");
        r3.setParameter("http.route.local-address", r4);
    }
}
