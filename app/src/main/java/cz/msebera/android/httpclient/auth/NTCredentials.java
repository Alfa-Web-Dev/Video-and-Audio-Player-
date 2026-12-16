package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.LangUtils;
import java.io.Serializable;
import java.security.Principal;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class NTCredentials implements Credentials, Serializable {
    private static final long serialVersionUID = -7385699315228907265L;
    private final String password;
    private final NTUserPrincipal principal;
    private final String workstation;

    @Deprecated
    public NTCredentials(String r6) {
        Args.notNull(r6, "Username:password string");
        int r3 = r6.indexOf(58);
        if (r3 < 0) goto L5;
        String r4 = r6.substring(0, r3);
        this.password = r6.substring(r3 + 1);
        r6 = r4;
    L6:
        int r5 = r6.indexOf(47);
        if (r5 < 0) goto L9;
        this.principal = new NTUserPrincipal(r6.substring(0, r5).toUpperCase(Locale.ROOT), r6.substring(r5 + 1));
    L10:
        this.workstation = null;
        return;
    L9:
        this.principal = new NTUserPrincipal(null, r6.substring(r5 + 1));
        goto L10
    L5:
        this.password = null;
        goto L6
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

    @Override // cz.msebera.android.httpclient.auth.Credentials
    public String getPassword() {
        return this.password;
    }

    public String getUserName() {
        return this.principal.getUsername();
    }

    @Override // cz.msebera.android.httpclient.auth.Credentials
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
        Args.notNull(r3, "User name");
        this.principal = new NTUserPrincipal(r6, r3);
        this.password = r4;
        if (r5 == null) goto L6;
        this.workstation = r5.toUpperCase(Locale.ROOT);
        return;
    L6:
        this.workstation = null;
    }
}
