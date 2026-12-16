package org.apache.http.conn.params;

import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.params.HttpAbstractParamBean;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
@NotThreadSafe
public class ConnManagerParamBean extends HttpAbstractParamBean {
    public ConnManagerParamBean(HttpParams r3) {
        super(r3);
    }

    @Deprecated
    public void setConnectionsPerRoute(ConnPerRouteBean r3) {
        this.params.setParameter("http.conn-manager.max-per-route", r3);
    }

    @Deprecated
    public void setMaxTotalConnections(int r3) {
        this.params.setIntParameter("http.conn-manager.max-total", r3);
    }

    public void setTimeout(long r3) {
        this.params.setLongParameter("http.conn-manager.timeout", r3);
    }
}
