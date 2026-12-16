package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class InputStreamEntity extends AbstractHttpEntity {
    private final InputStream content;
    private final long length;

    public InputStreamEntity(InputStream r3) {
        this(r3, -1);
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException {
        return this.content;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        return this.length;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isStreaming() {
        return true;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r12) throws IOException {
        Args.notNull(r12, "Output stream");
        InputStream r3 = this.content;
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L8
        long r5 = this.length;     // Catch: Throwable -> L8
        if (r5 >= 0) goto L11;
    L5:
        int r6 = r3.read(r4);     // Catch: Throwable -> L8
        if (r6 == (-1)) goto L17;
        r12.write(r4, 0, r6);     // Catch: Throwable -> L8
    L17:
        r3.close();
        return;
    L11:
        if (r5 <= 0) goto L17;
        int r7 = r3.read(r4, 0, (int) Math.min(4096, r5));     // Catch: Throwable -> L8
        if (r7 == (-1)) goto L17;
        r12.write(r4, 0, r7);     // Catch: Throwable -> L8
        r5 = r5 - ((long) r7);
    L8:
        th = move-exception;
        r3.close();
        throw th;
    }

    public InputStreamEntity(InputStream r3, long r4) {
        this(r3, r4, null);
    }

    public InputStreamEntity(InputStream r3, ContentType r4) {
        this(r3, -1, r4);
    }

    public InputStreamEntity(InputStream r3, long r4, ContentType r5) {
        this.content = (InputStream) Args.notNull(r3, "Source input stream");
        this.length = r4;
        if (r5 == null) goto L6;
        setContentType(r5.toString());
        return;
    }
}
