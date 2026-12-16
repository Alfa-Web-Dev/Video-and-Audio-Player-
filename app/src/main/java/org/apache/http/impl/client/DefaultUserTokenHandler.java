package org.apache.http.impl.client;

import java.security.Principal;
import javax.net.ssl.SSLSession;
import org.apache.http.annotation.Immutable;
import org.apache.http.auth.AuthScheme;
import org.apache.http.auth.AuthState;
import org.apache.http.auth.Credentials;
import org.apache.http.client.UserTokenHandler;
import org.apache.http.conn.HttpRoutedConnection;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class DefaultUserTokenHandler implements UserTokenHandler {
    public DefaultUserTokenHandler() {
    }

    private static Principal getAuthPrincipal(AuthState r3) {
        AuthScheme r4 = r3.getAuthScheme();
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.isComplete() == true) goto L7;
        return null;
    L7:
        if (r4.isConnectionBased() == false) goto L15;
        Credentials r5 = r3.getCredentials();
        if (r5 != null) goto L11;
        return null;
    L11:
        return r5.getUserPrincipal();
    L15:
        return null;
    }

    @Override // org.apache.http.client.UserTokenHandler
    public Object getUserToken(HttpContext r3) {
        AuthState r4 = (AuthState) r3.getAttribute("http.auth.target-scope");
        if (r4 == null) goto L7;
        Principal r5 = getAuthPrincipal(r4);
        if (r5 != null) goto L8;
        r5 = getAuthPrincipal((AuthState) r3.getAttribute("http.auth.proxy-scope"));
    L8:
        if (r5 != null) goto L15;
        HttpRoutedConnection r6 = (HttpRoutedConnection) r3.getAttribute("http.connection");
        if (r6.isOpen() == false) goto L15;
        SSLSession r7 = r6.getSSLSession();
        if (r7 == null) goto L15;
        return r7.getLocalPrincipal();
    L15:
        return r5;
    L7:
        r5 = null;
        goto L8
    }
}
