package org.apache.http.auth;

import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class AuthState {
    private AuthScheme authScheme;
    private AuthScope authScope;
    private Credentials credentials;

    public AuthState() {
    }

    public AuthScheme getAuthScheme() {
        return this.authScheme;
    }

    public AuthScope getAuthScope() {
        return this.authScope;
    }

    public Credentials getCredentials() {
        return this.credentials;
    }

    public void invalidate() {
        this.authScheme = null;
        this.authScope = null;
        this.credentials = null;
    }

    public boolean isValid() {
        if (this.authScheme == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void setAuthScheme(AuthScheme r3) {
        if (r3 != null) goto L5;
        invalidate();
        return;
    L5:
        this.authScheme = r3;
    }

    public void setAuthScope(AuthScope r3) {
        this.authScope = r3;
    }

    public void setCredentials(Credentials r3) {
        this.credentials = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("auth scope [");
        r3.append(this.authScope);
        r3.append("]; credentials set [");
        if (this.credentials == null) goto L5;
        String r4 = "true";
    L6:
        r3.append(r4);
        r3.append("]");
        return r3.toString();
    L5:
        r4 = "false";
        goto L6
    }
}
