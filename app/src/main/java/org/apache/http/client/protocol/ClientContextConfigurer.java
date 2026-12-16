package org.apache.http.client.protocol;

import java.util.List;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.auth.AuthSchemeRegistry;
import org.apache.http.client.CookieStore;
import org.apache.http.client.CredentialsProvider;
import org.apache.http.cookie.CookieSpecRegistry;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class ClientContextConfigurer implements ClientContext {
    private final HttpContext context;

    public ClientContextConfigurer(HttpContext r3) {
        if (r3 == null) goto L7;
        this.context = r3;
        return;
    L7:
        throw new IllegalArgumentException("HTTP context may not be null");
    }

    @Deprecated
    public void setAuthSchemePref(List<String> r3) {
        this.context.setAttribute("http.auth.scheme-pref", r3);
    }

    public void setAuthSchemeRegistry(AuthSchemeRegistry r3) {
        this.context.setAttribute("http.authscheme-registry", r3);
    }

    public void setCookieSpecRegistry(CookieSpecRegistry r3) {
        this.context.setAttribute("http.cookiespec-registry", r3);
    }

    public void setCookieStore(CookieStore r3) {
        this.context.setAttribute("http.cookie-store", r3);
    }

    public void setCredentialsProvider(CredentialsProvider r3) {
        this.context.setAttribute("http.auth.credentials-provider", r3);
    }
}
