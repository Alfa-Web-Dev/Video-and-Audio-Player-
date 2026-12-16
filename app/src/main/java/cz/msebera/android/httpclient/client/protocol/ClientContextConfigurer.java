package cz.msebera.android.httpclient.client.protocol;

import cz.msebera.android.httpclient.auth.AuthSchemeRegistry;
import cz.msebera.android.httpclient.client.CookieStore;
import cz.msebera.android.httpclient.client.CredentialsProvider;
import cz.msebera.android.httpclient.cookie.CookieSpecRegistry;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class ClientContextConfigurer implements ClientContext {
    private final HttpContext context;

    public ClientContextConfigurer(HttpContext r3) {
        Args.notNull(r3, "HTTP context");
        this.context = r3;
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
