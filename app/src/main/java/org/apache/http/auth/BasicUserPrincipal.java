package org.apache.http.auth;

import java.io.Serializable;
import java.security.Principal;
import org.apache.http.annotation.Immutable;
import org.apache.http.util.LangUtils;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public final class BasicUserPrincipal implements Principal, Serializable {
    private static final long serialVersionUID = -2266305184969850467L;
    private final String username;

    public BasicUserPrincipal(String r3) {
        if (r3 == null) goto L7;
        this.username = r3;
        return;
    L7:
        throw new IllegalArgumentException("User name may not be null");
    }

    @Override // java.security.Principal
    public boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof BasicUserPrincipal) == true) goto L8;
        return false;
    L8:
        if (LangUtils.equals(this.username, ((BasicUserPrincipal) r3).username) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // java.security.Principal
    public String getName() {
        return this.username;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return LangUtils.hashCode(17, this.username);
    }

    @Override // java.security.Principal
    public String toString() {
        return "[principal: " + this.username + "]";
    }
}
