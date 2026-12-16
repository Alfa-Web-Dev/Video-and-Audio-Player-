package com.google.api.client.http;

import com.google.api.client.util.StreamingContent;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LowLevelHttpRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f35257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f35259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private StreamingContent f35260d;

    public LowLevelHttpRequest() {
        this.f35257a = -1;
    }

    public abstract void a(String r3, String r4);

    public abstract LowLevelHttpResponse b();

    public final String c() {
        return this.f35258b;
    }

    public final long d() {
        return this.f35257a;
    }

    public final String e() {
        return this.f35259c;
    }

    public final StreamingContent f() {
        return this.f35260d;
    }

    public final void g(String r3) {
        this.f35258b = r3;
    }

    public final void h(long r3) {
        this.f35257a = r3;
    }

    public final void i(String r3) {
        this.f35259c = r3;
    }

    public final void j(StreamingContent r3) {
        this.f35260d = r3;
    }

    public void k(int r3, int r4) {
    }
}
