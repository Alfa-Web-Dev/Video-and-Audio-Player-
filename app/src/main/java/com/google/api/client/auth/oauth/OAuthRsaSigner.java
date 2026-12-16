package com.google.api.client.auth.oauth;

import com.google.api.client.util.Base64;
import com.google.api.client.util.Beta;
import com.google.api.client.util.SecurityUtils;
import com.google.api.client.util.StringUtils;
import java.security.PrivateKey;
import java.security.Signature;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class OAuthRsaSigner implements OAuthSigner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PrivateKey f34978a;

    @Override // com.google.api.client.auth.oauth.OAuthSigner
    public String a() {
        return "RSA-SHA1";
    }

    @Override // com.google.api.client.auth.oauth.OAuthSigner
    public String b(String r3) {
        Signature r4 = SecurityUtils.a();
        byte[] r5 = StringUtils.a(r3);
        return Base64.b(SecurityUtils.c(r4, this.f34978a, r5));
    }
}
