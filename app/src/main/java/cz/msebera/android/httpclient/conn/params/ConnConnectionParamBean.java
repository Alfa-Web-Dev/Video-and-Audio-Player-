package cz.msebera.android.httpclient.conn.params;

import cz.msebera.android.httpclient.params.HttpAbstractParamBean;
import cz.msebera.android.httpclient.params.HttpParams;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class ConnConnectionParamBean extends HttpAbstractParamBean {
    public ConnConnectionParamBean(HttpParams r3) {
        super(r3);
    }

    @Deprecated
    public void setMaxStatusLineGarbage(int r3) {
        this.params.setIntParameter("http.connection.max-status-line-garbage", r3);
    }
}
