package com.google.api.client.auth.oauth2;

import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.UrlEncodedContent;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.JsonObjectParser;
import com.google.api.client.util.GenericData;
import com.google.api.client.util.Key;
import com.google.api.client.util.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public class TokenRequest extends GenericData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    HttpRequestInitializer f35003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HttpExecuteInterceptor f35004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpTransport f35005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final JsonFactory f35006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GenericUrl f35007e;

    @Key("grant_type")
    private String grantType;

    @Key("scope")
    private String scopes;

    public TokenRequest(HttpTransport r3, JsonFactory r4, GenericUrl r5, String r6) {
        this.f35005c = (HttpTransport) Preconditions.d(r3);
        this.f35006d = (JsonFactory) Preconditions.d(r4);
        h(r5);
        f(r6);
    }

    public TokenResponse b() {
        return (TokenResponse) executeUnparsed().m(TokenResponse.class);
    }

    public TokenRequest c(String r3, Object r4) {
        return (TokenRequest) super.set(r3, r4);
    }

    public TokenRequest e(HttpExecuteInterceptor r3) {
        this.f35004b = r3;
        return this;
    }

    public final HttpResponse executeUnparsed() {
        HttpRequest r3 = this.f35005c.d(new AnonymousClass1(this)).b(this.f35007e, new UrlEncodedContent(this));
        r3.v(new JsonObjectParser(this.f35006d));
        r3.y(false);
        HttpResponse r4 = r3.a();
        if (r4.l() == false) goto L6;
        return r4;
    L6:
        throw TokenResponseException.f(this.f35006d, r4);
    }

    public TokenRequest f(String r3) {
        this.grantType = (String) Preconditions.d(r3);
        return this;
    }

    public TokenRequest g(HttpRequestInitializer r3) {
        this.f35003a = r3;
        return this;
    }

    public TokenRequest h(GenericUrl r3) {
        this.f35007e = r3;
        if (r3.l() != null) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.a(r4);
        return this;
    L5:
        r4 = false;
        goto L6
    }

    @Override // com.google.api.client.util.GenericData
    public /* bridge */ /* synthetic */ GenericData set(String r3, Object r4) {
        return c(r3, r4);
    }
}
