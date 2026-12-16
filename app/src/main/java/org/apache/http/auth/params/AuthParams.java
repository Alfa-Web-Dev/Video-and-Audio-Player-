package org.apache.http.auth.params;

import org.apache.http.annotation.Immutable;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public final class AuthParams {
    private AuthParams() {
    }

    public static String getCredentialCharset(HttpParams r3) {
        if (r3 == null) goto L8;
        String r4 = (String) r3.getParameter("http.auth.credential-charset");
        if (r4 != null) goto L9;
        return "US-ASCII";
    L9:
        return r4;
    L8:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }

    public static void setCredentialCharset(HttpParams r3, String r4) {
        if (r3 == null) goto L6;
        r3.setParameter("http.auth.credential-charset", r4);
        return;
    L6:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    }
}
