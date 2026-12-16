package com.google.api.client.auth.oauth2;

import com.facebook.internal.NativeProtocol;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;

/* JADX INFO: loaded from: classes4.dex */
public class AuthorizationCodeResponseUrl extends GenericUrl {

    @Key
    private String code;

    @Key
    private String error;

    @Key(NativeProtocol.BRIDGE_ARG_ERROR_DESCRIPTION)
    private String errorDescription;

    @Key("error_uri")
    private String errorUri;

    @Key
    private String state;

    public AuthorizationCodeResponseUrl B() {
        return (AuthorizationCodeResponseUrl) super.j();
    }

    public AuthorizationCodeResponseUrl C(String r3, Object r4) {
        return (AuthorizationCodeResponseUrl) super.s(r3, r4);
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
