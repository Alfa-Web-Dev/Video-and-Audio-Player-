package com.google.api.client.auth.oauth2;

import com.facebook.internal.ServerProtocol;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public class AuthorizationCodeTokenRequest extends TokenRequest {

    @Key
    private String code;

    @Key(ServerProtocol.DIALOG_PARAM_REDIRECT_URI)
    private String redirectUri;

    @Override // com.google.api.client.auth.oauth2.TokenRequest
    public /* bridge */ /* synthetic */ TokenRequest c(String r3, Object r4) {
        return i(r3, r4);
    }

    @Override // com.google.api.client.auth.oauth2.TokenRequest
    public /* bridge */ /* synthetic */ TokenRequest f(String r3) {
        return j(r3);
    }

    @Override // com.google.api.client.auth.oauth2.TokenRequest
    public /* bridge */ /* synthetic */ TokenRequest h(GenericUrl r3) {
        return l(r3);
    }

    public AuthorizationCodeTokenRequest i(String r3, Object r4) {
        return (AuthorizationCodeTokenRequest) super.c(r3, r4);
    }

    public AuthorizationCodeTokenRequest j(String r3) {
        return (AuthorizationCodeTokenRequest) super.f(r3);
    }

    public AuthorizationCodeTokenRequest l(GenericUrl r3) {
        return (AuthorizationCodeTokenRequest) super.h(r3);
    }

    @Override // com.google.api.client.auth.oauth2.TokenRequest, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return i(r3, r4);
    }
}
