package org.apache.http.conn.params;

import org.apache.http.annotation.Immutable;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@Immutable
public final class ConnManagerParams implements ConnManagerPNames {
    private static final ConnPerRoute DEFAULT_CONN_PER_ROUTE = null;
    public static final int DEFAULT_MAX_TOTAL_CONNECTIONS = 20;

    static {
        DEFAULT_CONN_PER_ROUTE = new AnonymousClass1();
    }

    public ConnManagerParams() {
    }

    @Deprecated
    public static ConnPerRoute getMaxConnectionsPerRoute(HttpParams r3) {
        if (r3 == null) goto L8;
        ConnPerRoute r4 = (ConnPerRoute) r3.getParameter("http.conn-manager.max-per-route");
        if (r4 == null) goto L6;
        return r4;
    L6:
        return DEFAULT_CONN_PER_ROUTE;
    L8:
        throw new IllegalArgumentException("HTTP parameters must not be null.");
    }

    @Deprecated
    public static int getMaxTotalConnections(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getIntParameter("http.conn-manager.max-total", 20);
    L6:
        throw new IllegalArgumentException("HTTP parameters must not be null.");
    }

    @Deprecated
    public static long getTimeout(HttpParams r3) {
        if (r3 == null) goto L10;
        Long r4 = (Long) r3.getParameter("http.conn-manager.timeout");
        if (r4 == null) goto L8;
        return r4.longValue();
    L8:
        return r3.getIntParameter("http.connection.timeout", 0);
    L10:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    @Deprecated
    public static void setMaxConnectionsPerRoute(HttpParams r3, ConnPerRoute r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.conn-manager.max-per-route", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters must not be null.");
    }

    @Deprecated
    public static void setMaxTotalConnections(HttpParams r3, int r4) {
        if (r3 == null) goto L6;
        r3.setIntParameter("http.conn-manager.max-total", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters must not be null.");
    }

    @Deprecated
    public static void setTimeout(HttpParams r3, long r4) {
        if (r3 == null) goto L6;
        r3.setLongParameter("http.conn-manager.timeout", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }
}
