package com.google.api.client.testing.http;

import com.google.api.client.http.HttpContent;
import com.google.api.client.util.Beta;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
@Beta
public class MockHttpContent implements HttpContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f35459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f35460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f35461c;

    @Override // com.google.api.client.http.HttpContent
    public boolean a() {
        return true;
    }

    @Override // com.google.api.client.http.HttpContent
    public long getLength() {
        return this.f35459a;
    }

    @Override // com.google.api.client.http.HttpContent
    public String getType() {
        return this.f35460b;
    }

    @Override // com.google.api.client.http.HttpContent, com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r3) {
        r3.write(this.f35461c);
        r3.flush();
    }
}
