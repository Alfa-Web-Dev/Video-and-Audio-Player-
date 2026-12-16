package org.apache.http.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class BasicHttpEntity extends AbstractHttpEntity {
    private InputStream content;
    private long length;

    public BasicHttpEntity() {
        this.length = -1;
    }

    @Override // org.apache.http.entity.AbstractHttpEntity, org.apache.http.HttpEntity
    public void consumeContent() throws IOException {
        InputStream r3 = this.content;
        if (r3 == null) goto L6;
        r3.close();
        return;
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IllegalStateException {
        InputStream r3 = this.content;
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Content has not been provided");
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.length;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        if (this.content == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void setContent(InputStream r3) {
        this.content = r3;
    }

    public void setContentLength(long r3) {
        this.length = r3;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream r5) throws IOException {
        if (r5 == null) goto L16;
        InputStream r3 = getContent();
        byte[] r4 = new byte[2048];     // Catch: Throwable -> L9
    L5:
        int r6 = r3.read(r4);     // Catch: Throwable -> L9
        if (r6 == (-1)) goto L11;
        r5.write(r4, 0, r6);     // Catch: Throwable -> L9
        goto L5
    L11:
        r3.close();
        return;
    L9:
        th = move-exception;
        r3.close();
        throw th;
    L16:
        throw new IllegalArgumentException("Output stream may not be null");
    }
}
