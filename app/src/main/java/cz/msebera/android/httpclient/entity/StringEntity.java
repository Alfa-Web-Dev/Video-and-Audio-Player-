package cz.msebera.android.httpclient.entity;

import cz.msebera.android.httpclient.protocol.HTTP;
import cz.msebera.android.httpclient.util.Args;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;

/* JADX INFO: loaded from: classes6.dex */
public class StringEntity extends AbstractHttpEntity implements Cloneable {
    protected final byte[] content;

    public StringEntity(String r3, ContentType r4) throws UnsupportedCharsetException {
        Args.notNull(r3, "Source string");
        if (r4 == null) goto L5;
        Charset r5 = r4.getCharset();
    L6:
        if (r5 != null) goto L8;
        r5 = HTTP.DEF_CONTENT_CHARSET;
    L8:
        this.content = r3.getBytes(r5);
        if (r4 == null) goto L12;
        setContentType(r4.toString());
        return;
    L12:
        return;
    L5:
        r5 = null;
        goto L6
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException {
        return new ByteArrayInputStream(this.content);
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        return this.content.length;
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
    public void writeTo(OutputStream r3) throws IOException {
        Args.notNull(r3, "Output stream");
        r3.write(this.content);
        r3.flush();
    }

    @Deprecated
    public StringEntity(String r3, String r4, String r5) throws UnsupportedEncodingException {
        Args.notNull(r3, "Source string");
        if (r4 != null) goto L6;
        r4 = "text/plain";
    L6:
        if (r5 != null) goto L9;
        r5 = "ISO-8859-1";
    L9:
        this.content = r3.getBytes(r5);
        setContentType(r4 + "; charset=" + r5);
    }

    public StringEntity(String r3, String r4) throws UnsupportedCharsetException {
        this(r3, ContentType.create(ContentType.TEXT_PLAIN.getMimeType(), r4));
    }

    public StringEntity(String r3, Charset r4) {
        this(r3, ContentType.create(ContentType.TEXT_PLAIN.getMimeType(), r4));
    }

    public StringEntity(String r3) throws UnsupportedEncodingException {
        this(r3, ContentType.DEFAULT_TEXT);
    }
}
