package cz.msebera.android.httpclient.auth.params;

import cz.msebera.android.httpclient.params.HttpAbstractParamBean;
import cz.msebera.android.httpclient.params.HttpParams;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class AuthParamBean extends HttpAbstractParamBean {
    public AuthParamBean(HttpParams r3) {
        super(r3);
    }

    public void setCredentialCharset(String r3) {
        AuthParams.setCredentialCharset(this.params, r3);
    }
}
