package cz.msebera.android.httpclient.cookie.params;

import cz.msebera.android.httpclient.params.HttpAbstractParamBean;
import cz.msebera.android.httpclient.params.HttpParams;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class CookieSpecParamBean extends HttpAbstractParamBean {
    public CookieSpecParamBean(HttpParams r3) {
        super(r3);
    }

    public void setDatePatterns(Collection<String> r3) {
        this.params.setParameter("http.protocol.cookie-datepatterns", r3);
    }

    public void setSingleHeader(boolean r3) {
        this.params.setBooleanParameter("http.protocol.single-cookie-header", r3);
    }
}
