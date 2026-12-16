package com.google.api.client.auth.oauth2;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public class PasswordTokenRequest extends TokenRequest {

    @Key
    private String password;

    @Key
    private String username;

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

    public PasswordTokenRequest i(String r3, Object r4) {
        return (PasswordTokenRequest) super.c(r3, r4);
    }

    public PasswordTokenRequest j(String r3) {
        return (PasswordTokenRequest) super.f(r3);
    }

    public PasswordTokenRequest l(GenericUrl r3) {
        return (PasswordTokenRequest) super.h(r3);
    }

    @Override // com.google.api.client.auth.oauth2.TokenRequest, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return i(r3, r4);
    }
}
