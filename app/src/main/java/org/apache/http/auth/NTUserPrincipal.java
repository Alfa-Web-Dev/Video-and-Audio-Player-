package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import java.util.Locale;
import org.apache.http.annotation.Immutable;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class NTUserPrincipal implements Principal, Serializable {
    private static final long serialVersionUID = -6870169797924406894L;
    private final String domain;
    private final String ntname;
    private final String username;

    public NTUserPrincipal(String r3, String r4) {
        if (r4 == null) goto L17;
        this.username = r4;
        if (r3 == null) goto L7;
        this.domain = r3.toUpperCase(Locale.ENGLISH);
    L8:
        String r5 = this.domain;
        if (r5 != null) goto L11;
    L14:
        this.ntname = r4;
        return;
    L11:
        if (r5.length() <= 0) goto L14;
        this.ntname = this.domain + '/' + r4;
        return;
    L7:
        this.domain = null;
        goto L8
    L17:
        throw new IllegalArgumentException("User name may not be null");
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
