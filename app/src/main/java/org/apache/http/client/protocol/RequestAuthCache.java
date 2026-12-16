package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.HttpException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthScope;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.Credentials;
import org.apache.http.client.AuthCache;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RequestAuthCache implements HttpRequestInterceptor {
    private final Log log;

    public RequestAuthCache() {
        this.log = LogFactory.getLog(getClass());
    }

    private void doPreemptiveAuth(HttpHost r5, AuthScheme r6, AuthState r7, CredentialsProvider r8) {
        String r3 = r6.getSchemeName();
        if (this.log.isDebugEnabled() == false) goto L5;
        this.log.debug("Re-using cached '" + r3 + "' auth scheme for " + r5);
    L5:
        Credentials r9 = r8.getCredentials(new AuthScope(r5.getHostName(), r5.getPort(), AuthScope.ANY_REALM, r3));
        if (r9 == null) goto L9;
        r7.setAuthScheme(r6);
        r7.setCredentials(r9);
        return;
    L9:
        this.log.debug("No credentials for preemptive authentication");
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r5, HttpContext r6) throws HttpException, IOException {
        if (r5 == null) goto L32;
        if (r6 == null) goto L30;
        AuthCache r7 = (AuthCache) r6.getAttribute("http.auth.auth-cache");
        if (r7 != null) goto L8;
        this.log.debug("Auth cache not set in the context");
        return;
    L8:
        CredentialsProvider r3 = (CredentialsProvider) r6.getAttribute("http.auth.credentials-provider");
        if (r3 != null) goto L12;
        this.log.debug("Credentials provider not set in the context");
        return;
    L12:
        HttpHost r4 = (HttpHost) r6.getAttribute("http.target_host");
        AuthState r8 = (AuthState) r6.getAttribute("http.auth.target-scope");
        if (r4 == null) goto L20;
        if (r8 == null) goto L20;
        if (r8.getAuthScheme() != null) goto L20;
        AuthScheme r9 = r7.get(r4);
        if (r9 == null) goto L20;
        doPreemptiveAuth(r4, r9, r8, r3);
    L20:
        HttpHost r10 = (HttpHost) r6.getAttribute("http.proxy_host");
        AuthState r11 = (AuthState) r6.getAttribute("http.auth.proxy-scope");
        if (r10 == null) goto L33;
        if (r11 != null) goto L24;
        return;
    L24:
        if (r11.getAuthScheme() != null) goto L35;
        AuthScheme r12 = r7.get(r10);
        if (r12 == null) goto L36;
        doPreemptiveAuth(r10, r12, r11, r3);
        return;
    L36:
        return;
    L35:
        return;
    L33:
        return;
    L30:
        throw new IllegalArgumentException("HTTP context may not be null");
    L32:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
