package com.google.api.client.http;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class FileContent extends AbstractInputStreamContent {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f35175c;

    @Override // com.google.api.client.http.HttpContent
    public boolean a() {
        return true;
    }

    @Override // com.google.api.client.http.AbstractInputStreamContent
    public InputStream c() {
        return new FileInputStream(this.f35175c);
    }

    @Override // com.google.api.client.http.AbstractInputStreamContent
    public /* bridge */ /* synthetic */ AbstractInputStreamContent e(String r3) {
        return f(r3);
    }

    public FileContent f(String r3) {
        return (FileContent) super.e(r3);
    }

    @Override // com.google.api.client.http.HttpContent
    public long getLength() {
        return this.f35175c.length();
    }
}
