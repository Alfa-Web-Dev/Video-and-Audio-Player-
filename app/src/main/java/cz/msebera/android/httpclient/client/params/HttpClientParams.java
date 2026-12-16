package cz.msebera.android.httpclient.client.params;

import cz.msebera.android.httpclient.params.HttpConnectionParams;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class HttpClientParams {
    private HttpClientParams() {
    }

    public static long getConnectionManagerTimeout(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        Long r4 = (Long) r3.getParameter("http.conn-manager.timeout");
        if (r4 == null) goto L7;
        return r4.longValue();
    L7:
        return HttpConnectionParams.getConnectionTimeout(r3);
    }

    public static String getCookiePolicy(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        String r4 = (String) r3.getParameter("http.protocol.cookie-policy");
        if (r4 != null) goto L6;
        return "best-match";
    L6:
        return r4;
    }

    public static boolean isAuthenticating(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getBooleanParameter("http.protocol.handle-authentication", true);
    }

    public static boolean isRedirecting(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        return r3.getBooleanParameter("http.protocol.handle-redirects", true);
    }

    public static void setAuthenticating(HttpParams r3, boolean r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setBooleanParameter("http.protocol.handle-authentication", r4);
    }

    public static void setConnectionManagerTimeout(HttpParams r3, long r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setLongParameter("http.conn-manager.timeout", r4);
    }

    public static void setCookiePolicy(HttpParams r3, String r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter("http.protocol.cookie-policy", r4);
    }

    public static void setRedirecting(HttpParams r3, boolean r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setBooleanParameter("http.protocol.handle-redirects", r4);
    }
}
