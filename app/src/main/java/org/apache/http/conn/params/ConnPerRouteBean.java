package org.apache.http.conn.params;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.http.annotation.ThreadSafe;
import org.apache.http.conn.routing.HttpRoute;

/* JADX INFO: loaded from: classes7.dex */
@ThreadSafe
public final class ConnPerRouteBean implements ConnPerRoute {
    public static final int DEFAULT_MAX_CONNECTIONS_PER_ROUTE = 2;
    private volatile int defaultMax;
    private final ConcurrentHashMap<HttpRoute, Integer> maxPerHostMap;

    public ConnPerRouteBean(int r3) {
        this.maxPerHostMap = new ConcurrentHashMap();
        setDefaultMaxPerRoute(r3);
    }

    @Deprecated
    public int getDefaultMax() {
        return this.defaultMax;
    }

    public int getDefaultMaxPerRoute() {
        return this.defaultMax;
    }

    @Override // org.apache.http.conn.params.ConnPerRoute
    public int getMaxForRoute(HttpRoute r3) {
        if (r3 == null) goto L10;
        Integer r4 = this.maxPerHostMap.get(r3);
        if (r4 == null) goto L8;
        return r4.intValue();
    L8:
        return this.defaultMax;
    L10:
        throw new IllegalArgumentException("HTTP route may not be null.");
    }

    public void setDefaultMaxPerRoute(int r3) {
        if (r3 < 1) goto L7;
        this.defaultMax = r3;
        return;
    L7:
        throw new IllegalArgumentException("The maximum must be greater than 0.");
    }

    public void setMaxForRoute(HttpRoute r3, int r4) {
        if (r3 == null) goto L10;
        if (r4 < 1) goto L8;
        this.maxPerHostMap.put(r3, Integer.valueOf(r4));
        return;
    L8:
        throw new IllegalArgumentException("The maximum must be greater than 0.");
    L10:
        throw new IllegalArgumentException("HTTP route may not be null.");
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
