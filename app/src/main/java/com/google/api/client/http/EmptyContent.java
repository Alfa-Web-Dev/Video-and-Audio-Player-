package com.google.api.client.http;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class EmptyContent implements HttpContent {
    public EmptyContent() {
    }

    @Override // com.google.api.client.http.HttpContent
    public boolean a() {
        return true;
    }

    @Override // com.google.api.client.http.HttpContent
    public long getLength() {
        return 0;
    }

    @Override // com.google.api.client.http.HttpContent
    public String getType() {
        return null;
    }

    @Override // com.google.api.client.http.HttpContent, com.google.api.client.util.StreamingContent
    public void writeTo(OutputStream r3) {
        r3.flush();
    }
}
