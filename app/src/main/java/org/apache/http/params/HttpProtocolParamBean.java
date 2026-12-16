package org.apache.http.params;

import org.apache.http.HttpVersion;

/* JADX INFO: loaded from: classes7.dex */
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
