package com.google.api.client.http.apache;

import com.google.api.client.util.Preconditions;
import java.net.URI;
import org.apache.http.client.methods.HttpEntityEnclosingRequestBase;

/* JADX INFO: loaded from: classes4.dex */
final class HttpExtensionMethod extends HttpEntityEnclosingRequestBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f35290a;

    public HttpExtensionMethod(String r3, String r4) {
        this.f35290a = (String) Preconditions.d(r3);
        setURI(URI.create(r4));
    }

    @Override // org.apache.http.client.methods.HttpRequestBase, org.apache.http.client.methods.HttpUriRequest
    public String getMethod() {
        return this.f35290a;
    }
}
