package org.apache.http.conn.params;

import java.net.InetAddress;
import org.apache.http.HttpHost;
import org.apache.http.annotation.Immutable;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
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
        if (r3 == null) goto L10;
        HttpHost r4 = (HttpHost) r3.getParameter("http.route.default-proxy");
        if (r4 != null) goto L6;
        return r4;
    L6:
        if (NO_HOST.equals(r4) == false) goto L12;
        return null;
    L12:
        return r4;
    L10:
        throw new IllegalArgumentException("Parameters must not be null.");
    }

    public static HttpRoute getForcedRoute(HttpParams r3) {
        if (r3 == null) goto L10;
        HttpRoute r4 = (HttpRoute) r3.getParameter("http.route.forced-route");
        if (r4 != null) goto L6;
        return r4;
    L6:
        if (NO_ROUTE.equals(r4) == false) goto L12;
        return null;
    L12:
        return r4;
    L10:
        throw new IllegalArgumentException("Parameters must not be null.");
    }

    public static InetAddress getLocalAddress(HttpParams r3) {
        if (r3 == null) goto L6;
        return (InetAddress) r3.getParameter("http.route.local-address");
    L6:
        throw new IllegalArgumentException("Parameters must not be null.");
    }

    public static void setDefaultProxy(HttpParams r3, HttpHost r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.route.default-proxy", r4);
        return;
    L6:
        throw new IllegalArgumentException("Parameters must not be null.");
    }

    public static void setForcedRoute(HttpParams r3, HttpRoute r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.route.forced-route", r4);
        return;
    L6:
        throw new IllegalArgumentException("Parameters must not be null.");
    }

    public static void setLocalAddress(HttpParams r3, InetAddress r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.route.local-address", r4);
        return;
    L6:
        throw new IllegalArgumentException("Parameters must not be null.");
    }
}
