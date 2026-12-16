package org.apache.http.entity;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.util.EntityUtils;

/* JADX INFO: loaded from: classes7.dex */
public class BufferedHttpEntity extends HttpEntityWrapper {
    private final byte[] buffer;

    public BufferedHttpEntity(HttpEntity r5) throws IOException {
        super(r5);
        if (r5.isRepeatable() == true) goto L5;
    L9:
        this.buffer = EntityUtils.toByteArray(r5);
        return;
    L5:
        if (r5.getContentLength() < 0) goto L9;
        this.buffer = null;
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        if (this.buffer == null) goto L7;
        return new ByteArrayInputStream(this.buffer);
    L7:
        return this.wrappedEntity.getContent();
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public long getContentLength() {
        byte[] r3 = this.buffer;
        if (r3 == null) goto L7;
        return r3.length;
    L7:
        return this.wrappedEntity.getContentLength();
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public boolean isChunked() {
        if (this.buffer == null) goto L5;
        return false;
    L5:
        if (this.wrappedEntity.isChunked() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public boolean isStreaming() {
        if (this.buffer == null) goto L5;
        return false;
    L5:
        if (this.wrappedEntity.isStreaming() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public void writeTo(OutputStream r3) throws IOException {
        if (r3 == null) goto L10;
        byte[] r4 = this.buffer;
        if (r4 == null) goto L7;
        r3.write(r4);
        return;
    L7:
        this.wrappedEntity.writeTo(r3);
        return;
    L10:
        throw new IllegalArgumentException("Output stream may not be null");
    }
}
