package org.apache.http.client.params;

import java.util.Collection;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.conn.ClientConnectionManagerFactory;
import org.apache.http.params.HttpAbstractParamBean;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class ClientParamBean extends HttpAbstractParamBean {
    public ClientParamBean(HttpParams r3) {
        super(r3);
    }

    public void setAllowCircularRedirects(boolean r3) {
        this.params.setBooleanParameter("http.protocol.allow-circular-redirects", r3);
    }

    @Deprecated
    public void setConnectionManagerFactory(ClientConnectionManagerFactory r3) {
        this.params.setParameter(ClientPNames.CONNECTION_MANAGER_FACTORY, r3);
    }

    public void setConnectionManagerFactoryClassName(String r3) {
        this.params.setParameter("http.connection-manager.factory-class-name", r3);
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
