package cz.msebera.android.httpclient.auth;

import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.message.TokenParser;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.LangUtils;
import java.io.Serializable;
import java.security.Principal;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class NTUserPrincipal implements Principal, Serializable {
    private static final long serialVersionUID = -6870169797924406894L;
    private final String domain;
    private final String ntname;
    private final String username;

    public NTUserPrincipal(String r3, String r4) {
        Args.notNull(r4, "User name");
        this.username = r4;
        if (r3 == null) goto L5;
        this.domain = r3.toUpperCase(Locale.ROOT);
    L6:
        String r5 = this.domain;
        if (r5 != null) goto L9;
    L12:
        this.ntname = r4;
        return;
    L9:
        if (r5.isEmpty() == true) goto L12;
        this.ntname = this.domain + TokenParser.ESCAPE + r4;
        return;
    L5:
        this.domain = null;
        goto L6
    }

    @Override // java.security.Principal
    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof NTUserPrincipal) == false) goto L12;
        NTUserPrincipal r5 = (NTUserPrincipal) r4;
        if (LangUtils.equals(this.username, r5.username) == true) goto L10;
        return false;
    L10:
        if (LangUtils.equals(this.domain, r5.domain) == false) goto L15;
        return true;
    L15:
        return false;
    L12:
        return false;
    }

    public String getDomain() {
        return this.domain;
    }

    @Override // java.security.Principal
    public String getName() {
        return this.ntname;
    }

    public String getUsername() {
        return this.username;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return LangUtils.hashCode(LangUtils.hashCode(17, this.username), this.domain);
    }

    @Override // java.security.Principal
    public String toString() {
        return this.ntname;
    }
}
