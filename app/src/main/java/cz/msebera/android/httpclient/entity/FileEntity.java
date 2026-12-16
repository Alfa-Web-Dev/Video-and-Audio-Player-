package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.util.Args;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class FileEntity extends AbstractHttpEntity implements Cloneable {
    protected final File file;

    @Deprecated
    public FileEntity(File r3, String r4) {
        this.file = (File) Args.notNull(r3, "File");
        setContentType(r4);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException {
        return new FileInputStream(this.file);
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        return this.file.length();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isStreaming() {
        return false;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r5) throws IOException {
        Args.notNull(r5, "Output stream");
        FileInputStream r3 = new FileInputStream(this.file);
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L7
    L4:
        int r6 = r3.read(r4);     // Catch: Throwable -> L7
        if (r6 == (-1)) goto L9;
        r5.write(r4, 0, r6);     // Catch: Throwable -> L7
        goto L4
    L9:
        r5.flush();     // Catch: Throwable -> L7
        r3.close();
        return;
    L7:
        th = move-exception;
        r3.close();
        throw th;
    }

    public FileEntity(File r3, ContentType r4) {
        this.file = (File) Args.notNull(r3, "File");
        if (r4 == null) goto L6;
        setContentType(r4.toString());
        return;
    }

    public FileEntity(File r3) {
        this.file = (File) Args.notNull(r3, "File");
    }
}
