package cz.msebera.android.httpclient.params;

import cz.msebera.android.httpclient.HttpVersion;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class HttpProtocolParamBean extends HttpAbstractParamBean {
    public HttpProtocolParamBean(HttpParams r3) {
        super(r3);
    }

    public void setContentCharset(String r3) {
        HttpProtocolParams.setContentCharset(this.params, r3);
    }

    public void setHttpElementCharset(String r3) {
        HttpProtocolParams.setHttpElementCharset(this.params, r3);
    }

    public void setUseExpectContinue(boolean r3) {
        HttpProtocolParams.setUseExpectContinue(this.params, r3);
    }

    public void setUserAgent(String r3) {
        HttpProtocolParams.setUserAgent(this.params, r3);
    }

    public void setVersion(HttpVersion r3) {
        HttpProtocolParams.setVersion(this.params, r3);
    }
}
