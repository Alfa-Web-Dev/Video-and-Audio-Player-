package org.apache.http.conn.params;

import java.net.InetAddress;
import org.apache.http.HttpHost;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.conn.routing.HttpRoute;
import org.apache.http.params.HttpAbstractParamBean;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class ConnRouteParamBean extends HttpAbstractParamBean {
    public ConnRouteParamBean(HttpParams r3) {
        super(r3);
    }

    public void setDefaultProxy(HttpHost r3) {
        this.params.setParameter("http.route.default-proxy", r3);
    }

    public void setForcedRoute(HttpRoute r3) {
        this.params.setParameter("http.route.forced-route", r3);
    }

    public void setLocalAddress(InetAddress r3) {
        this.params.setParameter("http.route.local-address", r3);
    }
}
