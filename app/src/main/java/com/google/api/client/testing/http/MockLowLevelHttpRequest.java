package com.google.api.client.testing.http;

import com.google.api.client.http.HttpMediaType;
import com.google.api.client.http.LowLevelHttpRequest;
import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Charsets;
import com.google.api.client.util.IOUtils;
import com.loopj.android.http.AsyncHttpClient;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockLowLevelHttpRequest extends LowLevelHttpRequest {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f35467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f35468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private MockLowLevelHttpResponse f35469g;

    public MockLowLevelHttpRequest(String r3) {
        this.f35468f = new HashMap();
        this.f35469g = new MockLowLevelHttpResponse();
        this.f35467e = r3;
    }

    @Override // com.google.api.client.http.LowLevelHttpRequest
    public void a(String r3, String r4) {
        String r5 = r3.toLowerCase();
        List r6 = (List) this.f35468f.get(r5);
        if (r6 != null) goto L5;
        r6 = new ArrayList();
        this.f35468f.put(r5, r6);
    L5:
        r6.add(r4);
    }

    @Override // com.google.api.client.http.LowLevelHttpRequest
    public LowLevelHttpResponse b() {
        return this.f35469g;
    }

    public String l() {
        if (f() != null) goto L6;
        return "";
    L6:
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        f().writeTo(r3);
        String r4 = c();
        if (r4 != null) goto L9;
    L11:
        String r5 = e();
        if (r5 == null) goto L14;
        HttpMediaType r6 = new HttpMediaType(r5);
    L15:
        if (r6 != null) goto L17;
    L20:
        Charset r7 = Charsets.f35526b;
    L22:
        return r3.toString(r7.name());
    L17:
        if (r6.e() == null) goto L20;
        r7 = r6.e();
        goto L22
    L14:
        r6 = null;
        goto L15
    L9:
        if (r4.contains(AsyncHttpClient.ENCODING_GZIP) == false) goto L11;
        GZIPInputStream r8 = new GZIPInputStream(new ByteArrayInputStream(r3.toByteArray()));
        r3 = new ByteArrayOutputStream();
        IOUtils.b(r8, r3);
        goto L11
    }

    public String m(String r3) {
        List r4 = (List) this.f35468f.get(r3.toLowerCase());
        if (r4 != null) goto L7;
        return null;
    L7:
        return (String) r4.get(0);
    }

    public MockLowLevelHttpRequest n(MockLowLevelHttpResponse r3) {
        this.f35469g = r3;
        return this;
    }
}
