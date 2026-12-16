package cz.msebera.android.httpclient.conn.params;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public final class ConnManagerParams implements ConnManagerPNames {
    private static final ConnPerRoute DEFAULT_CONN_PER_ROUTE = null;
    public static final int DEFAULT_MAX_TOTAL_CONNECTIONS = 20;

    static {
        DEFAULT_CONN_PER_ROUTE = new AnonymousClass1();
    }

    public ConnManagerParams() {
    }

    public static ConnPerRoute getMaxConnectionsPerRoute(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        ConnPerRoute r4 = (ConnPerRoute) r3.getParameter("http.conn-manager.max-per-route");
        if (r4 == null) goto L5;
        return r4;
    L5:
        return DEFAULT_CONN_PER_ROUTE;
    }

    public static int getMaxTotalConnections(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getIntParameter("http.conn-manager.max-total", 20);
    }

    @Deprecated
    public static long getTimeout(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getLongParameter("http.conn-manager.timeout", 0);
    }

    public static void setMaxConnectionsPerRoute(HttpParams r3, ConnPerRoute r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter("http.conn-manager.max-per-route", r4);
    }

    public static void setMaxTotalConnections(HttpParams r3, int r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setIntParameter("http.conn-manager.max-total", r4);
    }

    @Deprecated
    public static void setTimeout(HttpParams r3, long r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setLongParameter("http.conn-manager.timeout", r4);
    }
}
