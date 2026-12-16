package com.google.api.client.http.apache;

import com.google.api.client.http.LowLevelHttpResponse;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.methods.HttpRequestBase;

/* JADX INFO: loaded from: classes4.dex */
final class ApacheHttpResponse extends LowLevelHttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HttpRequestBase f35284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HttpResponse f35285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Header[] f35286c;

    ApacheHttpResponse(HttpRequestBase r3, HttpResponse r4) {
        this.f35284a = r3;
        this.f35285b = r4;
        this.f35286c = r4.getAllHeaders();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public void a() {
        this.f35284a.abort();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public InputStream b() {
        HttpEntity r3 = this.f35285b.getEntity();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getContent();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String c() {
        HttpEntity r3 = this.f35285b.getEntity();
        if (r3 == null) goto L8;
        Header r4 = r3.getContentEncoding();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getValue();
    L8:
        return null;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String d() {
        HttpEntity r3 = this.f35285b.getEntity();
        if (r3 == null) goto L8;
        Header r4 = r3.getContentType();
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.getValue();
    L8:
        return null;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public int e() {
        return this.f35286c.length;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String f(int r3) {
        return this.f35286c[r3].getName();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String g(int r3) {
        return this.f35286c[r3].getValue();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String h() {
        StatusLine r3 = this.f35285b.getStatusLine();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getReasonPhrase();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public int i() {
        StatusLine r3 = this.f35285b.getStatusLine();
        if (r3 != null) goto L7;
        return 0;
    L7:
        return r3.getStatusCode();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String j() {
        StatusLine r3 = this.f35285b.getStatusLine();
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.toString();
    }
}
