package org.apache.http.entity;

import java.io.IOException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractHttpEntity implements HttpEntity {
    protected boolean chunked;
    protected Header contentEncoding;
    protected Header contentType;

    protected AbstractHttpEntity() {
    }

    @Override // org.apache.http.HttpEntity
    public void consumeContent() throws IOException {
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return this.contentEncoding;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.contentType;
    }

    @Override // org.apache.http.HttpEntity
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
