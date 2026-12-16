package com.google.api.client.testing.http;

import com.google.api.client.http.LowLevelHttpResponse;
import com.google.api.client.testing.util.TestableByteArrayInputStream;
import com.google.api.client.util.Beta;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StringUtils;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockLowLevelHttpResponse extends LowLevelHttpResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InputStream f35470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f35472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f35473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List f35474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List f35475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f35476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f35477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f35478i;

    public MockLowLevelHttpResponse() {
        this.f35472c = 200;
        this.f35474e = new ArrayList();
        this.f35475f = new ArrayList();
        this.f35477h = -1;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public void a() {
        this.f35478i = true;
        super.a();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public InputStream b() {
        return this.f35470a;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String c() {
        return this.f35476g;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public final String d() {
        return this.f35471b;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public int e() {
        return this.f35474e.size();
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String f(int r3) {
        return (String) this.f35474e.get(r3);
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String g(int r3) {
        return (String) this.f35475f.get(r3);
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String h() {
        return this.f35473d;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public int i() {
        return this.f35472c;
    }

    @Override // com.google.api.client.http.LowLevelHttpResponse
    public String j() {
        StringBuilder r3 = new StringBuilder();
        r3.append(this.f35472c);
        String r4 = this.f35473d;
        if (r4 == null) goto L6;
        r3.append(r4);
    L6:
        return r3.toString();
    }

    public MockLowLevelHttpResponse k(String r3, String r4) {
        this.f35474e.add(Preconditions.d(r3));
        this.f35475f.add(Preconditions.d(r4));
        return this;
    }

    public MockLowLevelHttpResponse l(String r3) {
        if (r3 != null) goto L6;
        return q();
    L6:
        return m(StringUtils.a(r3));
    }

    public MockLowLevelHttpResponse m(byte[] r3) {
        if (r3 == null) goto L4;
        this.f35470a = new TestableByteArrayInputStream(r3);
        n(r3.length);
        return this;
    L4:
        return q();
    }

    public MockLowLevelHttpResponse n(long r3) {
        this.f35477h = r3;
        if (r3 < (-1)) goto L5;
        boolean r4 = true;
    L6:
        Preconditions.a(r4);
        return this;
    L5:
        r4 = false;
        goto L6
    }

    public MockLowLevelHttpResponse o(String r3) {
        this.f35471b = r3;
        return this;
    }

    public MockLowLevelHttpResponse p(int r3) {
        this.f35472c = r3;
        return this;
    }

    public MockLowLevelHttpResponse q() {
        this.f35470a = null;
        n(0);
        return this;
    }
}
