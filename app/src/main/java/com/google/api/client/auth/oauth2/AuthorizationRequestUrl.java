package com.google.api.client.auth.oauth2;

import com.facebook.internal.ServerProtocol;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public class AuthorizationRequestUrl extends GenericUrl {

    @Key("client_id")
    private String clientId;

    @Key(ServerProtocol.DIALOG_PARAM_REDIRECT_URI)
    private String redirectUri;

    @Key(ServerProtocol.DIALOG_PARAM_RESPONSE_TYPE)
    private String responseTypes;

    @Key("scope")
    private String scopes;

    @Key
    private String state;

    public AuthorizationRequestUrl B() {
        return (AuthorizationRequestUrl) super.j();
    }

    public AuthorizationRequestUrl C(String r3, Object r4) {
        return (AuthorizationRequestUrl) super.s(r3, r4);
    }

    @Override // com.google.api.client.http.GenericUrl, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ GenericData clone() {
        return B();
    }

    @Override // com.google.api.client.http.GenericUrl
    public /* bridge */ /* synthetic */ GenericUrl j() {
        return B();
    }

    @Override // com.google.api.client.http.GenericUrl
    public /* bridge */ /* synthetic */ GenericUrl s(String r3, Object r4) {
        return C(r3, r4);
    }

    @Override // com.google.api.client.http.GenericUrl, com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return C(r3, r4);
    }

    @Override // com.google.api.client.http.GenericUrl, com.google.api.client.util.GenericData, java.util.AbstractMap
    public /* bridge */ /* synthetic */ Object clone() {
        return B();
    }
}
