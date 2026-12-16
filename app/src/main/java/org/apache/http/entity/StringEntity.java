package org.apache.http.entity;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes7.dex */
public class StringEntity extends AbstractHttpEntity implements Cloneable {
    protected final byte[] content;

    public StringEntity(String r3, String r4, String r5) throws UnsupportedEncodingException {
        if (r3 == null) goto L11;
        if (r4 != null) goto L6;
        r4 = "text/plain";
    L6:
        if (r5 != null) goto L8;
        r5 = "ISO-8859-1";
    L8:
        this.content = r3.getBytes(r5);
        StringBuffer r6 = new StringBuffer();
        r6.append(r4);
        r6.append("; charset=");
        r6.append(r5);
        setContentType(r6.toString());
        return;
    L11:
        throw new IllegalArgumentException("Source string may not be null");
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return new ByteArrayInputStream(this.content);
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.content.length;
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
    public void writeTo(OutputStream r3) throws IOException {
        if (r3 == null) goto L6;
        r3.write(this.content);
        r3.flush();
        return;
    L6:
        throw new IllegalArgumentException("Output stream may not be null");
    }

    public StringEntity(String r3, String r4) throws UnsupportedEncodingException {
        this(r3, null, r4);
    }

    public StringEntity(String r3) throws UnsupportedEncodingException {
        this(r3, null);
    }
}
