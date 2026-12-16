package cz.msebera.android.httpclient.conn.params;

import cz.msebera.android.httpclient.params.HttpAbstractParamBean;
import cz.msebera.android.httpclient.params.HttpParams;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class ConnManagerParamBean extends HttpAbstractParamBean {
    public ConnManagerParamBean(HttpParams r3) {
        super(r3);
    }

    public void setConnectionsPerRoute(ConnPerRouteBean r3) {
        this.params.setParameter("http.conn-manager.max-per-route", r3);
    }

    public void setMaxTotalConnections(int r3) {
        this.params.setIntParameter("http.conn-manager.max-total", r3);
    }

    public void setTimeout(long r3) {
        this.params.setLongParameter("http.conn-manager.timeout", r3);
    }
}
