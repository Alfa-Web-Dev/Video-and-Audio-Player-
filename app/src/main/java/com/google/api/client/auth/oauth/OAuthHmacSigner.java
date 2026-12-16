package com.google.api.client.auth.oauth;

import com.google.api.client.util.Base64;
import com.google.api.client.util.Beta;
import com.google.api.client.util.StringUtils;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public final class OAuthHmacSigner implements OAuthSigner {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f34964b;

    @Override // com.google.api.client.auth.oauth.OAuthSigner
    public String a() {
        return "HMAC-SHA1";
    }

    @Override // com.google.api.client.auth.oauth.OAuthSigner
    public String b(String r4) {
        StringBuilder r3 = new StringBuilder();
        String r5 = this.f34963a;
        if (r5 == null) goto L5;
        r3.append(OAuthParameters.g(r5));
    L5:
        r3.append('&');
        String r6 = this.f34964b;
        if (r6 == null) goto L8;
        r3.append(OAuthParameters.g(r6));
    L8:
        SecretKeySpec r7 = new SecretKeySpec(StringUtils.a(r3.toString()), "HmacSHA1");
        Mac r8 = Mac.getInstance("HmacSHA1");
        r8.init(r7);
        return Base64.b(r8.doFinal(StringUtils.a(r4)));
    }
}
