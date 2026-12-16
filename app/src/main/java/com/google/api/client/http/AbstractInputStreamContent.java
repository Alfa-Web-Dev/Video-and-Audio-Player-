package com.google.api.client.http;

import com.google.api.client.util.IOUtils;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractInputStreamContent implements HttpContent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f35167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f35168b;

    public AbstractInputStreamContent(String r3) {
        this.f35168b = true;
        e(r3);
    }

    public final boolean b() {
        return this.f35168b;
    }

    public abstract InputStream c();

    public AbstractInputStreamContent d(boolean r3) {
        this.f35168b = r3;
        return this;
    }

    public AbstractInputStreamContent e(String r3) {
        this.f35167a = r3;
        return this;
    }

    @Override // com.google.api.client.http.HttpContent
    public String getType() {
        return this.f35167a;
    }

    @Override // com.google.api.client.http.HttpContent, com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r3) {
        IOUtils.c(c(), r3, this.f35168b);
        r3.flush();
    }
}
