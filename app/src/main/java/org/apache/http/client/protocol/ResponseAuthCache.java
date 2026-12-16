package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.client.AuthCache;
import org.apache.http.impl.client.BasicAuthCache;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class ResponseAuthCache implements HttpResponseInterceptor {
    private final Log log;

    public ResponseAuthCache() {
        this.log = LogFactory.getLog(getClass());
    }

    private void cache(AuthCache r4, HttpHost r5, AuthState r6) {
        AuthScheme r3 = r6.getAuthScheme();
        if (r6.getAuthScope() != null) goto L5;
        return;
    L5:
        if (r6.getCredentials() != null) goto L7;
        r4.remove(r5);
        return;
    L7:
        if (this.log.isDebugEnabled() == false) goto L9;
        this.log.debug("Caching '" + r3.getSchemeName() + "' auth scheme for " + r5);
    L9:
        r4.put(r5, r3);
    }

    private boolean isCachable(AuthState r3) {
        AuthScheme r4 = r3.getAuthScheme();
        if (r4 != null) goto L5;
    L15:
        return false;
    L5:
        if (r4.isComplete() == false) goto L15;
        String r5 = r4.getSchemeName();
        if (r5.equalsIgnoreCase("Basic") == false) goto L10;
        return true;
    L10:
        if (r5.equalsIgnoreCase("Digest") == true) goto L16;
        return false;
    L16:
        return true;
    }

    @Override // org.apache.http.HttpResponseInterceptor
    public void process(HttpResponse r5, HttpContext r6) throws HttpException, IOException {
        if (r5 == null) goto L24;
        if (r6 == null) goto L22;
        AuthCache r3 = (AuthCache) r6.getAttribute("http.auth.auth-cache");
        HttpHost r4 = (HttpHost) r6.getAttribute("http.target_host");
        AuthState r7 = (AuthState) r6.getAttribute("http.auth.target-scope");
        if (r4 == null) goto L12;
        if (r7 == null) goto L12;
        if (isCachable(r7) == false) goto L12;
        if (r3 != null) goto L11;
        r3 = new BasicAuthCache();
        r6.setAttribute("http.auth.auth-cache", r3);
    L11:
        cache(r3, r4, r7);
    L12:
        HttpHost r8 = (HttpHost) r6.getAttribute("http.proxy_host");
        AuthState r9 = (AuthState) r6.getAttribute("http.auth.proxy-scope");
        if (r8 == null) goto L25;
        if (r9 != null) goto L16;
        return;
    L16:
        if (isCachable(r9) == false) goto L27;
        if (r3 != null) goto L19;
        r3 = new BasicAuthCache();
        r6.setAttribute("http.auth.auth-cache", r3);
    L19:
        cache(r3, r8, r9);
        return;
    L27:
        return;
    L25:
        return;
    L22:
        throw new IllegalArgumentException("HTTP context may not be null");
    L24:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
