package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import org.apache.http.annotation.Immutable;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class UsernamePasswordCredentials implements Credentials, Serializable {
    private static final long serialVersionUID = 243343858802739403L;
    private final String password;
    private final BasicUserPrincipal principal;

    public UsernamePasswordCredentials(String r4) {
        if (r4 == null) goto L11;
        int r3 = r4.indexOf(58);
        if (r3 < 0) goto L8;
        this.principal = new BasicUserPrincipal(r4.substring(0, r3));
        this.password = r4.substring(r3 + 1);
        return;
    L8:
        this.principal = new BasicUserPrincipal(r4);
        this.password = null;
        return;
    L11:
        throw new IllegalArgumentException("Username:password string may not be null");
    }

    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof UsernamePasswordCredentials) == true) goto L8;
        return false;
    L8:
        if (LangUtils.equals(this.principal, ((UsernamePasswordCredentials) r3).principal) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // org.apache.http.auth.Credentials
    public String getPassword() {
        return this.password;
    }

    public String getUserName() {
        return this.principal.getName();
    }

    @Override // org.apache.http.auth.Credentials
    public Principal getUserPrincipal() {
        return this.principal;
    }

    public int hashCode() {
        return this.principal.hashCode();
    }

    public String toString() {
        return this.principal.toString();
    }

    public UsernamePasswordCredentials(String r3, String r4) {
        if (r3 == null) goto L7;
        this.principal = new BasicUserPrincipal(r3);
        this.password = r4;
        return;
    L7:
        throw new IllegalArgumentException("Username may not be null");
    }
}
