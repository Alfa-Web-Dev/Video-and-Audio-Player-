package org.apache.http.entity;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class FileEntity extends AbstractHttpEntity implements Cloneable {
    protected final File file;

    public FileEntity(File r3, String r4) {
        if (r3 == null) goto L7;
        this.file = r3;
        setContentType(r4);
        return;
    L7:
        throw new IllegalArgumentException("File may not be null");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return new FileInputStream(this.file);
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.file.length();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream r5) throws IOException {
        if (r5 == null) goto L16;
        FileInputStream r3 = new FileInputStream(this.file);
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L8
    L5:
        int r6 = r3.read(r4);     // Catch: Throwable -> L8
        if (r6 == (-1)) goto L10;
        r5.write(r4, 0, r6);     // Catch: Throwable -> L8
        goto L5
    L10:
        r5.flush();     // Catch: Throwable -> L8
        r3.close();
        return;
    L8:
        th = move-exception;
        r3.close();
        throw th;
    L16:
        throw new IllegalArgumentException("Output stream may not be null");
    }
}
