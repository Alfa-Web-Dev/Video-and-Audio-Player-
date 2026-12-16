package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import java.util.Locale;
import org.apache.http.annotation.Immutable;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class NTCredentials implements Credentials, Serializable {
    private static final long serialVersionUID = -7385699315228907265L;
    private final String password;
    private final NTUserPrincipal principal;
    private final String workstation;

    public NTCredentials(String r6) {
        if (r6 == null) goto L15;
        int r3 = r6.indexOf(58);
        if (r3 < 0) goto L7;
        String r4 = r6.substring(0, r3);
        this.password = r6.substring(r3 + 1);
        r6 = r4;
    L8:
        int r5 = r6.indexOf(47);
        if (r5 < 0) goto L11;
        this.principal = new NTUserPrincipal(r6.substring(0, r5).toUpperCase(Locale.ENGLISH), r6.substring(r5 + 1));
    L12:
        this.workstation = null;
        return;
    L11:
        this.principal = new NTUserPrincipal(null, r6.substring(r5 + 1));
        goto L12
    L7:
        this.password = null;
        goto L8
    L15:
        throw new IllegalArgumentException("Username:password string may not be null");
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof NTCredentials) == false) goto L12;
        NTCredentials r5 = (NTCredentials) r4;
        if (LangUtils.equals(this.principal, r5.principal) == true) goto L10;
        return false;
    L10:
        if (LangUtils.equals(this.workstation, r5.workstation) == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public String getDomain() {
        return this.principal.getDomain();
    }

    @Override // org.apache.http.auth.Credentials
    public String getPassword() {
        return this.password;
    }

    public String getUserName() {
        return this.principal.getUsername();
    }

    @Override // org.apache.http.auth.Credentials
    public Principal getUserPrincipal() {
        return this.principal;
    }

    public String getWorkstation() {
        return this.workstation;
    }

    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(17, this.principal), this.workstation);
    }

    public String toString() {
        return "[principal: " + this.principal + "][workstation: " + this.workstation + "]";
    }

    public NTCredentials(String r3, String r4, String r5, String r6) {
        if (r3 == null) goto L11;
        this.principal = new NTUserPrincipal(r6, r3);
        this.password = r4;
        if (r5 == null) goto L8;
        this.workstation = r5.toUpperCase(Locale.ENGLISH);
        return;
    L8:
        this.workstation = null;
        return;
    L11:
        throw new IllegalArgumentException("User name may not be null");
    }
}
