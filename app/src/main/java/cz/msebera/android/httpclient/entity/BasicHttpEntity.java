package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.impl.io.EmptyInputStream;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class BasicHttpEntity extends AbstractHttpEntity {
    private InputStream content;
    private long length;

    public BasicHttpEntity() {
        this.length = -1;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IllegalStateException {
        if (this.content == null) goto L5;
        boolean r3 = true;
    L6:
        Asserts.check(r3, "Content has not been provided");
        return this.content;
    L5:
        r3 = false;
        goto L6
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
        InputStream r3 = this.content;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3 == EmptyInputStream.INSTANCE) goto L10;
        return true;
    L10:
        return false;
    }

    public void setContent(InputStream r3) {
        this.content = r3;
    }

    public void setContentLength(long r3) {
        this.length = r3;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r5) throws IOException {
        Args.notNull(r5, "Output stream");
        InputStream r3 = getContent();
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L8
    L4:
        int r6 = r3.read(r4);     // Catch: Throwable -> L8
        if (r6 == (-1)) goto L10;
        r5.write(r4, 0, r6);     // Catch: Throwable -> L8
        goto L4
    L10:
        r3.close();
        return;
    L8:
        th = move-exception;
        r3.close();
        throw th;
    }
}
