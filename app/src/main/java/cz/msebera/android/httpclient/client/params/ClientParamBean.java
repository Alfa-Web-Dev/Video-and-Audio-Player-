package cz.msebera.android.httpclient.client.params;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.params.HttpAbstractParamBean;
import cz.msebera.android.httpclient.params.HttpParams;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class ClientParamBean extends HttpAbstractParamBean {
    public ClientParamBean(HttpParams r3) {
        super(r3);
    }

    public void setAllowCircularRedirects(boolean r3) {
        this.params.setBooleanParameter("http.protocol.allow-circular-redirects", r3);
    }

    @Deprecated
    public void setConnectionManagerFactoryClassName(String r3) {
        this.params.setParameter("http.connection-manager.factory-class-name", r3);
    }

    public void setConnectionManagerTimeout(long r3) {
        this.params.setLongParameter("http.conn-manager.timeout", r3);
    }

    public void setCookiePolicy(String r3) {
        this.params.setParameter("http.protocol.cookie-policy", r3);
    }

    public void setDefaultHeaders(Collection<Header> r3) {
        this.params.setParameter("http.default-headers", r3);
    }

    public void setDefaultHost(HttpHost r3) {
        this.params.setParameter("http.default-host", r3);
    }

    public void setHandleAuthentication(boolean r3) {
        this.params.setBooleanParameter("http.protocol.handle-authentication", r3);
    }

    public void setHandleRedirects(boolean r3) {
        this.params.setBooleanParameter("http.protocol.handle-redirects", r3);
    }

    public void setMaxRedirects(int r3) {
        this.params.setIntParameter("http.protocol.max-redirects", r3);
    }

    public void setRejectRelativeRedirect(boolean r3) {
        this.params.setBooleanParameter("http.protocol.reject-relative-redirect", r3);
    }

    public void setVirtualHost(HttpHost r3) {
        this.params.setParameter("http.virtual-host", r3);
    }
}
