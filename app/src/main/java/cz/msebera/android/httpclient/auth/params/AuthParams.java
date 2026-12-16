package cz.msebera.android.httpclient.auth.params;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.protocol.HTTP;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public final class AuthParams {
    private AuthParams() {
    }

    public static String getCredentialCharset(HttpParams r3) {
        Args.notNull(r3, "HTTP parameters");
        String r4 = (String) r3.getParameter("http.auth.credential-charset");
        if (r4 == null) goto L5;
        return r4;
    L5:
        return HTTP.DEF_PROTOCOL_CHARSET.name();
    }

    public static void setCredentialCharset(HttpParams r3, String r4) {
        Args.notNull(r3, "HTTP parameters");
        r3.setParameter("http.auth.credential-charset", r4);
    }
}
