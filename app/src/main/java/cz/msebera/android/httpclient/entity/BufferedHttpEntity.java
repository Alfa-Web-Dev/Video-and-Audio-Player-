package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.util.Args;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class BufferedHttpEntity extends HttpEntityWrapper {
    private final byte[] buffer;

    public BufferedHttpEntity(HttpEntity r5) throws IOException {
        super(r5);
        if (r5.isRepeatable() == true) goto L5;
    L9:
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        r5.writeTo(r3);
        r3.flush();
        this.buffer = r3.toByteArray();
        return;
    L5:
        if (r5.getContentLength() < 0) goto L9;
        this.buffer = null;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException {
        if (this.buffer == null) goto L7;
        return new ByteArrayInputStream(this.buffer);
    L7:
        return super.getContent();
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        byte[] r3 = this.buffer;
        if (r3 == null) goto L7;
        return r3.length;
    L7:
        return super.getContentLength();
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public boolean isChunked() {
        if (this.buffer == null) goto L5;
        return false;
    L5:
        if (super.isChunked() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public boolean isStreaming() {
        if (this.buffer == null) goto L5;
        return false;
    L5:
        if (super.isStreaming() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // cz.msebera.android.httpclient.entity.HttpEntityWrapper, cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r3) throws IOException {
        Args.notNull(r3, "Output stream");
        byte[] r4 = this.buffer;
        if (r4 == null) goto L6;
        r3.write(r4);
        return;
    L6:
        super.writeTo(r3);
    }
}
