package com.google.api.client.http;

import com.google.api.client.util.Charsets;
import com.google.api.client.util.IOUtils;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractHttpContent implements HttpContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HttpMediaType f35165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f35166b;

    protected AbstractHttpContent(String r3) {
        if (r3 != null) goto L4;
        HttpMediaType r4 = null;
    L5:
        this(r4);
        return;
    L4:
        r4 = new HttpMediaType(r3);
        goto L5
    }

    public static long c(HttpContent r3) {
        if (r3.a() == true) goto L7;
        return -1;
    L7:
        return IOUtils.a(r3);
    }

    @Override // com.google.api.client.http.HttpContent
    public boolean a() {
        return true;
    }

    protected long b() {
        return c(this);
    }

    protected final Charset d() {
        HttpMediaType r3 = this.f35165a;
        if (r3 == null) goto L10;
        if (r3.e() == null) goto L10;
        return this.f35165a.e();
    L10:
        return Charsets.f35525a;
    }

    public final HttpMediaType e() {
        return this.f35165a;
    }

    @Override // com.google.api.client.http.HttpContent
    public long getLength() {
        if (this.f35166b != (-1)) goto L6;
        this.f35166b = b();
    L6:
        return this.f35166b;
    }

    @Override // com.google.api.client.http.HttpContent
    public String getType() {
        HttpMediaType r3 = this.f35165a;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.a();
    }

    protected AbstractHttpContent(HttpMediaType r3) {
        this.f35166b = -1;
        this.f35165a = r3;
    }
}
