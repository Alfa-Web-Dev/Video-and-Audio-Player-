package org.apache.http.cookie.params;

import java.util.Collection;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.params.HttpAbstractParamBean;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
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
