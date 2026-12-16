package org.apache.http.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class InputStreamEntity extends AbstractHttpEntity {
    private static final int BUFFER_SIZE = 2048;
    private final InputStream content;
    private final long length;

    public InputStreamEntity(InputStream r3, long r4) {
        if (r3 == null) goto L7;
        this.content = r3;
        this.length = r4;
        return;
    L7:
        throw new IllegalArgumentException("Source input stream may not be null");
    }

    @Override // org.apache.http.entity.AbstractHttpEntity, org.apache.http.HttpEntity
    public void consumeContent() throws IOException {
        this.content.close();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return this.content;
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
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream r12) throws IOException {
        if (r12 == null) goto L23;
        InputStream r3 = this.content;
        byte[] r4 = new byte[2048];     // Catch: Throwable -> L9
        long r5 = this.length;     // Catch: Throwable -> L9
        if (r5 >= 0) goto L12;
    L6:
        int r6 = r3.read(r4);     // Catch: Throwable -> L9
        if (r6 == (-1)) goto L18;
        r12.write(r4, 0, r6);     // Catch: Throwable -> L9
    L18:
        r3.close();
        return;
    L12:
        if (r5 <= 0) goto L18;
        int r7 = r3.read(r4, 0, (int) Math.min(2048, r5));     // Catch: Throwable -> L9
        if (r7 == (-1)) goto L18;
        r12.write(r4, 0, r7);     // Catch: Throwable -> L9
        r5 = r5 - ((long) r7);
    L9:
        th = move-exception;
        r3.close();
        throw th;
    L23:
        throw new IllegalArgumentException("Output stream may not be null");
    }
}
