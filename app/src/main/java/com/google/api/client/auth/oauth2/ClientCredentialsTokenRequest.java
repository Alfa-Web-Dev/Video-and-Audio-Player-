package com.google.api.client.auth.oauth2;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;

/* JADX INFO: loaded from: classes4.dex */
public class ClientCredentialsTokenRequest extends TokenRequest {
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

    public ClientCredentialsTokenRequest i(String r3, Object r4) {
        return (ClientCredentialsTokenRequest) super.c(r3, r4);
    }

    public ClientCredentialsTokenRequest j(String r3) {
        return (ClientCredentialsTokenRequest) super.f(r3);
    }

    public ClientCredentialsTokenRequest l(GenericUrl r3) {
        return (ClientCredentialsTokenRequest) super.h(r3);
    }

    @Override // com.google.api.client.auth.oauth2.TokenRequest, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return i(r3, r4);
    }
}
