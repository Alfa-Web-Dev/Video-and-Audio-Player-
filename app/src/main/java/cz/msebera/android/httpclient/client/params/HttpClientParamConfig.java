package cz.msebera.android.httpclient.client.params;

import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.client.config.RequestConfig;
import cz.msebera.android.httpclient.params.HttpParams;
import java.net.InetAddress;
import java.util.Collection;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class HttpClientParamConfig {
    private HttpClientParamConfig() {
    }

    public static RequestConfig getRequestConfig(HttpParams r3) {
        return getRequestConfig(r3, RequestConfig.DEFAULT);
    }

    public static RequestConfig getRequestConfig(HttpParams r4, RequestConfig r5) {
        RequestConfig.Builder r6 = RequestConfig.copy(r5).setSocketTimeout(r4.getIntParameter("http.socket.timeout", r5.getSocketTimeout())).setStaleConnectionCheckEnabled(r4.getBooleanParameter("http.connection.stalecheck", r5.isStaleConnectionCheckEnabled())).setConnectTimeout(r4.getIntParameter("http.connection.timeout", r5.getConnectTimeout())).setExpectContinueEnabled(r4.getBooleanParameter("http.protocol.expect-continue", r5.isExpectContinueEnabled())).setAuthenticationEnabled(r4.getBooleanParameter("http.protocol.handle-authentication", r5.isAuthenticationEnabled())).setCircularRedirectsAllowed(r4.getBooleanParameter("http.protocol.allow-circular-redirects", r5.isCircularRedirectsAllowed())).setConnectionRequestTimeout((int) r4.getLongParameter("http.conn-manager.timeout", r5.getConnectionRequestTimeout())).setMaxRedirects(r4.getIntParameter("http.protocol.max-redirects", r5.getMaxRedirects())).setRedirectsEnabled(r4.getBooleanParameter("http.protocol.handle-redirects", r5.isRedirectsEnabled())).setRelativeRedirectsAllowed(!r4.getBooleanParameter("http.protocol.reject-relative-redirect", !r5.isRelativeRedirectsAllowed()));
        HttpHost r3 = (HttpHost) r4.getParameter("http.route.default-proxy");
        if (r3 == null) goto L5;
        r6.setProxy(r3);
    L5:
        InetAddress r7 = (InetAddress) r4.getParameter("http.route.local-address");
        if (r7 == null) goto L8;
        r6.setLocalAddress(r7);
    L8:
        Collection<String> r8 = (Collection) r4.getParameter("http.auth.target-scheme-pref");
        if (r8 == null) goto L11;
        r6.setTargetPreferredAuthSchemes(r8);
    L11:
        Collection<String> r9 = (Collection) r4.getParameter("http.auth.proxy-scheme-pref");
        if (r9 == null) goto L14;
        r6.setProxyPreferredAuthSchemes(r9);
    L14:
        String r10 = (String) r4.getParameter("http.protocol.cookie-policy");
        if (r10 == null) goto L18;
        r6.setCookieSpec(r10);
    L18:
        return r6.build();
    }
}
