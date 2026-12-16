package com.google.api.client.http.apache;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.StreamingContent;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.entity.AbstractHttpEntity;

/* JADX INFO: loaded from: classes4.dex */
final class ContentEntity extends AbstractHttpEntity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f35288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StreamingContent f35289b;

    ContentEntity(long r3, StreamingContent r4) {
        this.f35288a = r3;
        this.f35289b = (StreamingContent) Preconditions.d(r4);
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() {
        throw new UnsupportedOperationException();
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.f35288a;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream r5) {
        if (this.f35288a == 0) goto L6;
        this.f35289b.writeTo(r5);
        return;
    }
}
