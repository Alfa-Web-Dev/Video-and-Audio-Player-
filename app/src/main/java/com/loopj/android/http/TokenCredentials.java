package com.loopj.android.http;

import cz.msebera.android.httpclient.auth.BasicUserPrincipal;
import cz.msebera.android.httpclient.auth.Credentials;
import java.security.Principal;

/* JADX INFO: loaded from: classes5.dex */
public class TokenCredentials implements Credentials {
    private Principal userPrincipal;

    public TokenCredentials(String r3) {
        this.userPrincipal = new BasicUserPrincipal(r3);
    }

    @Override // cz.msebera.android.httpclient.auth.Credentials
    public String getPassword() {
        return null;
    }

    @Override // cz.msebera.android.httpclient.auth.Credentials
    public Principal getUserPrincipal() {
        return this.userPrincipal;
    }
}
