package org.apache.http.client.entity;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.entity.HttpEntityWrapper;

/* JADX INFO: loaded from: classes7.dex */
abstract class DecompressingEntity extends HttpEntityWrapper {
    private static final int BUFFER_SIZE = 2048;
    private InputStream content;

    public DecompressingEntity(HttpEntity r3) {
        super(r3);
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        if (this.wrappedEntity.isStreaming() == false) goto L10;
        if (this.content != null) goto L8;
        this.content = getDecompressingInputStream(this.wrappedEntity.getContent());
    L8:
        return this.content;
    L10:
        return getDecompressingInputStream(this.wrappedEntity.getContent());
    }

    abstract InputStream getDecompressingInputStream(InputStream r3) throws IOException;

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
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
