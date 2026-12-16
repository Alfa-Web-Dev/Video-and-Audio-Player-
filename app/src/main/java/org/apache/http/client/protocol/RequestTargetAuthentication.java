package org.apache.http.client.protocol;

import java.io.IOException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestInterceptor;
import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ContextAwareAuthScheme;
import org.apache.http.auth.Credentials;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class RequestTargetAuthentication implements HttpRequestInterceptor {
    private final Log log;

    public RequestTargetAuthentication() {
        this.log = LogFactory.getLog(getClass());
    }

    @Override // org.apache.http.HttpRequestInterceptor
    public void process(HttpRequest r4, HttpContext r5) throws HttpException, IOException {
        if (r4 == null) goto L40;
        if (r5 == null) goto L38;
        if (r4.getRequestLine().getMethod().equalsIgnoreCase("CONNECT") == false) goto L8;
        return;
    L8:
        if (r4.containsHeader("Authorization") == true) goto L46;
        AuthState r3 = (AuthState) r5.getAttribute("http.auth.target-scope");
        if (r3 != null) goto L14;
        this.log.debug("Target auth state not set in the context");
        return;
    L14:
        AuthScheme r6 = r3.getAuthScheme();
        if (r6 == null) goto L47;
        Credentials r7 = r3.getCredentials();
        if (r7 != null) goto L22;
        this.log.debug("User credentials not available");
        return;
    L22:
        if (r3.getAuthScope() == null) goto L24;
    L41:
    L28:
        e = move-exception;
        if (this.log.isErrorEnabled() == false) goto L44;
        this.log.error("Authentication error: " + e.getMessage());
        return;
    L44:
        return;
    L26:
        if ((r6 instanceof ContextAwareAuthScheme) == false) goto L30;
        Header r8 = ((ContextAwareAuthScheme) r6).authenticate(r7, r4, r5);     // Catch: AuthenticationException -> L28
    L31:
        r4.addHeader(r8);     // Catch: AuthenticationException -> L28
        return;
    L30:
        r8 = r6.authenticate(r7, r4);     // Catch: AuthenticationException -> L28
        goto L31
    L24:
        if (r6.isConnectionBased() == false) goto L41;
        return;
    L47:
        return;
    L46:
        return;
    L38:
        throw new IllegalArgumentException("HTTP context may not be null");
    L40:
        throw new IllegalArgumentException("HTTP request may not be null");
    }
}
