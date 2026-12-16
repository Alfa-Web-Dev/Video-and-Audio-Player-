package org.apache.http.conn.params;

import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.params.HttpAbstractParamBean;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class ConnConnectionParamBean extends HttpAbstractParamBean {
    public ConnConnectionParamBean(HttpParams r3) {
        super(r3);
    }

    public void setMaxStatusLineGarbage(int r3) {
        this.params.setIntParameter("http.connection.max-status-line-garbage", r3);
    }
}
