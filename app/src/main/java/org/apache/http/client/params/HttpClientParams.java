package org.apache.http.client.params;

import org.apache.http.annotation.Immutable;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class HttpClientParams {
    private HttpClientParams() {
    }

    public static String getCookiePolicy(HttpParams r3) {
        if (r3 == null) goto L8;
        String r4 = (String) r3.getParameter("http.protocol.cookie-policy");
        if (r4 != null) goto L9;
        return "best-match";
    L9:
        return r4;
    L8:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static boolean isAuthenticating(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getBooleanParameter("http.protocol.handle-authentication", true);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static boolean isRedirecting(HttpParams r3) {
        if (r3 == null) goto L6;
        return r3.getBooleanParameter("http.protocol.handle-redirects", true);
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setAuthenticating(HttpParams r3, boolean r4) {
        if (r3 == null) goto L6;
        r3.setBooleanParameter("http.protocol.handle-authentication", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setCookiePolicy(HttpParams r3, String r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.protocol.cookie-policy", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setRedirecting(HttpParams r3, boolean r4) {
        if (r3 == null) goto L6;
        r3.setBooleanParameter("http.protocol.handle-redirects", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }
}
