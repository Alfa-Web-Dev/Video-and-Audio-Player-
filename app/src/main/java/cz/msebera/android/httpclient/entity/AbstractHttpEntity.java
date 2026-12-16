package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.message.BasicHeader;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractHttpEntity implements HttpEntity {
    protected static final int OUTPUT_BUFFER_SIZE = 4096;
    protected boolean chunked;
    protected Header contentEncoding;
    protected Header contentType;

    protected AbstractHttpEntity() {
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    @Deprecated
    public void consumeContent() throws IOException {
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public Header getContentEncoding() {
        return this.contentEncoding;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public Header getContentType() {
        return this.contentType;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isChunked() {
        return this.chunked;
    }

    public void setChunked(boolean r3) {
        this.chunked = r3;
    }

    public void setContentEncoding(Header r3) {
        this.contentEncoding = r3;
    }

    public void setContentType(Header r3) {
        this.contentType = r3;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append('[');
        if (this.contentType == null) goto L6;
        r3.append("Content-Type: ");
        r3.append(this.contentType.getValue());
        r3.append(',');
    L6:
        if (this.contentEncoding == null) goto L8;
        r3.append("Content-Encoding: ");
        r3.append(this.contentEncoding.getValue());
        r3.append(',');
    L8:
        long r4 = getContentLength();
        if (r4 < 0) goto L11;
        r3.append("Content-Length: ");
        r3.append(r4);
        r3.append(',');
    L11:
        r3.append("Chunked: ");
        r3.append(this.chunked);
        r3.append(']');
        return r3.toString();
    }

    public void setContentEncoding(String r3) {
        if (r3 == null) goto L4;
        BasicHeader r4 = new BasicHeader("Content-Encoding", r3);
    L5:
        setContentEncoding(r4);
        return;
    L4:
        r4 = null;
        goto L5
    }

    public void setContentType(String r3) {
        if (r3 == null) goto L4;
        BasicHeader r4 = new BasicHeader("Content-Type", r3);
    L5:
        setContentType(r4);
        return;
    L4:
        r4 = null;
        goto L5
    }
}
