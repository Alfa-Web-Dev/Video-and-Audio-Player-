package cz.msebera.android.httpclient.params;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class HttpConnectionParamBean extends HttpAbstractParamBean {
    public HttpConnectionParamBean(HttpParams r3) {
        super(r3);
    }

    public void setConnectionTimeout(int r3) {
        HttpConnectionParams.setConnectionTimeout(this.params, r3);
    }

    public void setLinger(int r3) {
        HttpConnectionParams.setLinger(this.params, r3);
    }

    public void setSoTimeout(int r3) {
        HttpConnectionParams.setSoTimeout(this.params, r3);
    }

    public void setSocketBufferSize(int r3) {
        HttpConnectionParams.setSocketBufferSize(this.params, r3);
    }

    public void setStaleCheckingEnabled(boolean r3) {
        HttpConnectionParams.setStaleCheckingEnabled(this.params, r3);
    }

    public void setTcpNoDelay(boolean r3) {
        HttpConnectionParams.setTcpNoDelay(this.params, r3);
    }
}
