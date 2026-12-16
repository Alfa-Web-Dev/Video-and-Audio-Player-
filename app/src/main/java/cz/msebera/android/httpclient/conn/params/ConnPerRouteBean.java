package cz.msebera.android.httpclient.conn.params;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.util.Args;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE)
@Deprecated
public final class ConnPerRouteBean implements ConnPerRoute {
    public static final int DEFAULT_MAX_CONNECTIONS_PER_ROUTE = 2;
    private volatile int defaultMax;
    private final ConcurrentHashMap<HttpRoute, Integer> maxPerHostMap;

    public ConnPerRouteBean(int r3) {
        this.maxPerHostMap = new ConcurrentHashMap();
        setDefaultMaxPerRoute(r3);
    }

    public int getDefaultMax() {
        return this.defaultMax;
    }

    public int getDefaultMaxPerRoute() {
        return this.defaultMax;
    }

    @Override // cz.msebera.android.httpclient.conn.params.ConnPerRoute
    public int getMaxForRoute(HttpRoute r3) {
        Args.notNull(r3, "HTTP route");
        Integer r4 = this.maxPerHostMap.get(r3);
        if (r4 == null) goto L7;
        return r4.intValue();
    L7:
        return this.defaultMax;
    }

    public void setDefaultMaxPerRoute(int r3) {
        Args.positive(r3, "Default max per route");
        this.defaultMax = r3;
    }

    public void setMaxForRoute(HttpRoute r3, int r4) {
        Args.notNull(r3, "HTTP route");
        Args.positive(r4, "Max per route");
        this.maxPerHostMap.put(r3, Integer.valueOf(r4));
    }

    public void setMaxForRoutes(Map<HttpRoute, Integer> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.maxPerHostMap.clear();
        this.maxPerHostMap.putAll(r3);
    }

    public String toString() {
        return this.maxPerHostMap.toString();
    }

    public ConnPerRouteBean() {
        this(2);
    }
}
