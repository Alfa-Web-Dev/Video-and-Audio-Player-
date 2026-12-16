package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.util.Args;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class ByteArrayEntity extends AbstractHttpEntity implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f81517b;

    @Deprecated
    protected final byte[] content;
    private final int len;
    private final int off;

    public ByteArrayEntity(byte[] r3, ContentType r4) {
        Args.notNull(r3, "Source byte array");
        this.content = r3;
        this.f81517b = r3;
        this.off = 0;
        this.len = r3.length;
        if (r4 == null) goto L6;
        setContentType(r4.toString());
        return;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() {
        return new ByteArrayInputStream(this.f81517b, this.off, this.len);
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        return this.len;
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
    public void writeTo(OutputStream r4) throws IOException {
        Args.notNull(r4, "Output stream");
        r4.write(this.f81517b, this.off, this.len);
        r4.flush();
    }

    public ByteArrayEntity(byte[] r3, int r4, int r5, ContentType r6) {
        Args.notNull(r3, "Source byte array");
        if (r4 < 0) goto L16;
        if (r4 > r3.length) goto L16;
        if (r5 < 0) goto L16;
        int r7 = r4 + r5;
        if (r7 < 0) goto L16;
        if (r7 > r3.length) goto L16;
        this.content = r3;
        this.f81517b = r3;
        this.off = r4;
        this.len = r5;
        if (r6 == null) goto L17;
        setContentType(r6.toString());
        return;
    L17:
        return;
    L16:
        throw new IndexOutOfBoundsException("off: " + r4 + " len: " + r5 + " b.length: " + r3.length);
    }

    public ByteArrayEntity(byte[] r3) {
        this(r3, null);
    }

    public ByteArrayEntity(byte[] r3, int r4, int r5) {
        this(r3, r4, r5, null);
    }
}
