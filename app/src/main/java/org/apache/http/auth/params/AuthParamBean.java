package org.apache.http.auth.params;

import org.apache.http.params.HttpAbstractParamBean;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class AuthParamBean extends HttpAbstractParamBean {
    public AuthParamBean(HttpParams r3) {
        super(r3);
    }

    public void setCredentialCharset(String r3) {
        AuthParams.setCredentialCharset(this.params, r3);
    }
}
