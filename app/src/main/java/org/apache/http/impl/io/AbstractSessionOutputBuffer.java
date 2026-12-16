package org.apache.http.impl.io;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.io.BufferInfo;
import org.apache.http.io.HttpTransportMetrics;
import org.apache.http.io.SessionOutputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSessionOutputBuffer implements SessionOutputBuffer, BufferInfo {
    private static final byte[] CRLF = null;
    private boolean ascii;
    private ByteArrayBuffer buffer;
    private String charset;
    private HttpTransportMetricsImpl metrics;
    private int minChunkLimit;
    private OutputStream outstream;

    static {
        CRLF = new byte[]{13, 10};
    }

    public AbstractSessionOutputBuffer() {
        this.charset = "US-ASCII";
        this.ascii = true;
        this.minChunkLimit = 512;
    }

    @Override // org.apache.http.io.BufferInfo
    public int available() {
        return capacity() - length();
    }

    @Override // org.apache.http.io.BufferInfo
    public int capacity() {
        return this.buffer.capacity();
    }

    protected HttpTransportMetricsImpl createTransportMetrics() {
        return new HttpTransportMetricsImpl();
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void flush() throws IOException {
        flushBuffer();
        this.outstream.flush();
    }

    protected void flushBuffer() throws IOException {
        int r3 = this.buffer.length();
        if (r3 <= 0) goto L6;
        this.outstream.write(this.buffer.buffer(), 0, r3);
        this.buffer.clear();
        this.metrics.incrementBytesTransferred(r3);
        return;
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.metrics;
    }

    protected void init(OutputStream r3, int r4, HttpParams r5) {
        if (r3 == null) goto L19;
        if (r4 <= 0) goto L17;
        if (r5 == null) goto L15;
        this.outstream = r3;
        this.buffer = new ByteArrayBuffer(r4);
        String r6 = HttpProtocolParams.getHttpElementCharset(r5);
        this.charset = r6;
        if (r6.equalsIgnoreCase("US-ASCII") == false) goto L8;
    L11:
        boolean r7 = true;
    L12:
        this.ascii = r7;
        this.minChunkLimit = r5.getIntParameter("http.connection.min-chunk-limit", 512);
        this.metrics = createTransportMetrics();
        return;
    L8:
        if (this.charset.equalsIgnoreCase("ASCII") == true) goto L11;
        r7 = false;
        goto L12
    L15:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    L17:
        throw new IllegalArgumentException("Buffer size may not be negative or zero");
    L19:
        throw new IllegalArgumentException("Input stream may not be null");
    }

    @Override // org.apache.http.io.BufferInfo
    public int length() {
        return this.buffer.length();
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void write(byte[] r3, int r4, int r5) throws IOException {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r5 <= this.minChunkLimit) goto L7;
    L14:
        flushBuffer();
        this.outstream.write(r3, r4, r5);
        this.metrics.incrementBytesTransferred(r5);
        return;
    L7:
        if (r5 > this.buffer.capacity()) goto L14;
        if (r5 <= (this.buffer.capacity() - this.buffer.length())) goto L12;
        flushBuffer();
    L12:
        this.buffer.append(r3, r4, r5);
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void writeLine(String r3) throws IOException {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.length() <= 0) goto L7;
        write(r3.getBytes(this.charset));
    L7:
        write(CRLF);
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void writeLine(CharArrayBuffer r5) throws IOException {
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.ascii == false) goto L15;
        int r3 = r5.length();
        int r4 = 0;
    L7:
        if (r3 <= 0) goto L16;
        int r6 = Math.min(this.buffer.capacity() - this.buffer.length(), r3);
        if (r6 <= 0) goto L12;
        this.buffer.append(r5, r4, r6);
    L12:
        if (this.buffer.isFull() == false) goto L14;
        flushBuffer();
    L14:
        r4 = r4 + r6;
        r3 = r3 - r6;
    L16:
        write(CRLF);
        return;
    L15:
        write(r5.toString().getBytes(this.charset));
        goto L16
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void write(byte[] r3) throws IOException {
        if (r3 != null) goto L4;
        return;
    L4:
        write(r3, 0, r3.length);
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void write(int r3) throws IOException {
        if (this.buffer.isFull() == false) goto L5;
        flushBuffer();
    L5:
        this.buffer.append(r3);
    }
}
