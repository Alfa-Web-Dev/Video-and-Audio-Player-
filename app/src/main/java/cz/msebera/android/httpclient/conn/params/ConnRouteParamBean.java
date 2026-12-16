package cz.msebera.android.httpclient.conn.params;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.params.HttpAbstractParamBean;
import cz.msebera.android.httpclient.params.HttpParams;
import java.net.InetAddress;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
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
