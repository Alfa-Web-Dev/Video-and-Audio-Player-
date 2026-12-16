package org.apache.http.impl.io;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.io.BufferInfo;
import org.apache.http.io.HttpTransportMetrics;
import org.apache.http.io.SessionInputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.util.ByteArrayBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSessionInputBuffer implements SessionInputBuffer, BufferInfo {
    private boolean ascii;
    private byte[] buffer;
    private int bufferlen;
    private int bufferpos;
    private String charset;
    private InputStream instream;
    private ByteArrayBuffer linebuffer;
    private int maxLineLen;
    private HttpTransportMetricsImpl metrics;
    private int minChunkLimit;

    public AbstractSessionInputBuffer() {
        this.linebuffer = null;
        this.charset = "US-ASCII";
        this.ascii = true;
        this.maxLineLen = -1;
        this.minChunkLimit = 512;
    }

    private int lineFromLineBuffer(CharArrayBuffer r6) throws IOException {
        int r3 = this.linebuffer.length();
        if (r3 > 0) goto L5;
    L11:
        int r4 = this.linebuffer.length();
        if (this.ascii == false) goto L14;
        r6.append(this.linebuffer, 0, r4);
    L15:
        this.linebuffer.clear();
        return r4;
    L14:
        String r5 = new String(this.linebuffer.buffer(), 0, r4, this.charset);
        r4 = r5.length();
        r6.append(r5);
        goto L15
    L5:
        if (this.linebuffer.byteAt(r3 - 1) != 10) goto L7;
        r3 = r3 - 1;
        this.linebuffer.setLength(r3);
    L7:
        if (r3 <= 0) goto L11;
        if (this.linebuffer.byteAt(r3 - 1) != 13) goto L11;
        this.linebuffer.setLength(r3 - 1);
        goto L11
    }

    private int lineFromReadBuffer(CharArrayBuffer r5, int r6) throws IOException {
        int r3 = this.bufferpos;
        this.bufferpos = r6 + 1;
        if (r6 > 0) goto L5;
    L7:
        int r7 = r6 - r3;
        if (this.ascii == false) goto L11;
        r5.append(this.buffer, r3, r7);
        return r7;
    L11:
        String r4 = new String(this.buffer, r3, r7, this.charset);
        r5.append(r4);
        return r4.length();
    L5:
        if (this.buffer[r6 - 1] != 13) goto L7;
        r6 = r6 - 1;
        goto L7
    }

    private int locateLF() {
        int r3 = this.bufferpos;
    L4:
        if (r3 >= this.bufferlen) goto L9;
        if (this.buffer[r3] == 10) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r3;
    L9:
        return -1;
    }

    @Override // org.apache.http.io.BufferInfo
    public int available() {
        return capacity() - length();
    }

    @Override // org.apache.http.io.BufferInfo
    public int capacity() {
        return this.buffer.length;
    }

    protected HttpTransportMetricsImpl createTransportMetrics() {
        return new HttpTransportMetricsImpl();
    }

    protected int fillBuffer() throws IOException {
        int r3 = this.bufferpos;
        if (r3 <= 0) goto L8;
        int r4 = this.bufferlen - r3;
        if (r4 <= 0) goto L7;
        byte[] r5 = this.buffer;
        System.arraycopy(r5, r3, r5, 0, r4);
    L7:
        this.bufferpos = 0;
        this.bufferlen = r4;
    L8:
        int r6 = this.bufferlen;
        byte[] r7 = this.buffer;
        int r8 = this.instream.read(r7, r6, r7.length - r6);
        if (r8 != (-1)) goto L11;
        return -1;
    L11:
        this.bufferlen = r6 + r8;
        this.metrics.incrementBytesTransferred(r8);
        return r8;
    }

    @Override // org.apache.http.io.SessionInputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.metrics;
    }

    protected boolean hasBufferedData() {
        if (this.bufferpos >= this.bufferlen) goto L6;
        return true;
    L6:
        return false;
    }

    protected void init(InputStream r3, int r4, HttpParams r5) {
        if (r3 == null) goto L17;
        if (r4 <= 0) goto L15;
        if (r5 == null) goto L13;
        this.instream = r3;
        this.buffer = new byte[r4];
        boolean r6 = false;
        this.bufferpos = 0;
        this.bufferlen = 0;
        this.linebuffer = new ByteArrayBuffer(r4);
        String r7 = HttpProtocolParams.getHttpElementCharset(r5);
        this.charset = r7;
        if (r7.equalsIgnoreCase("US-ASCII") == false) goto L8;
    L9:
        r6 = true;
    L10:
        this.ascii = r6;
        this.maxLineLen = r5.getIntParameter("http.connection.max-line-length", -1);
        this.minChunkLimit = r5.getIntParameter("http.connection.min-chunk-limit", 512);
        this.metrics = createTransportMetrics();
        return;
    L8:
        if (this.charset.equalsIgnoreCase("ASCII") == false) goto L10;
    L13:
        throw new IllegalArgumentException("HTTP parameters may not be null");
    L15:
        throw new IllegalArgumentException("Buffer size may not be negative or zero");
    L17:
        throw new IllegalArgumentException("Input stream may not be null");
    }

    @Override // org.apache.http.io.BufferInfo
    public int length() {
        return this.bufferlen - this.bufferpos;
    }

    @Override // org.apache.http.io.SessionInputBuffer
    public int read() throws IOException {
    L3:
        if (hasBufferedData() == true) goto L7;
        if (fillBuffer() != (-1)) goto L3;
        return -1;
    L7:
        byte[] r3 = this.buffer;
        int r4 = this.bufferpos;
        this.bufferpos = r4 + 1;
        return r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // org.apache.http.io.SessionInputBuffer
    public int readLine(CharArrayBuffer r8) throws IOException {
        if (r8 == null) goto L34;
        boolean r3 = true;
        int r4 = 0;
    L5:
        if (r3 == false) goto L27;
        int r5 = locateLF();
        if (r5 == (-1)) goto L15;
        if (this.linebuffer.isEmpty() == true) goto L11;
        int r6 = r5 + 1;
        int r7 = this.bufferpos;
        this.linebuffer.append(this.buffer, r7, r6 - r7);
        this.bufferpos = r6;
    L13:
        r3 = false;
    L21:
        if (this.maxLineLen <= 0) goto L5;
        if (this.linebuffer.length() < this.maxLineLen) goto L5;
        throw new IOException("Maximum line length limit exceeded");
    L11:
        return lineFromReadBuffer(r8, r5);
    L15:
        if (hasBufferedData() == false) goto L17;
        int r9 = this.bufferlen;
        int r10 = this.bufferpos;
        this.linebuffer.append(this.buffer, r10, r9 - r10);
        this.bufferpos = this.bufferlen;
    L17:
        r4 = fillBuffer();
        if (r4 != (-1)) goto L21;
    L27:
        if (r4 != (-1)) goto L32;
        if (this.linebuffer.isEmpty() == false) goto L32;
        return -1;
    L32:
        return lineFromLineBuffer(r8);
    L34:
        throw new IllegalArgumentException("Char array buffer may not be null");
    }

    @Override // org.apache.http.io.SessionInputBuffer
    public int read(byte[] r3, int r4, int r5) throws IOException {
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (hasBufferedData() == false) goto L10;
        int r6 = Math.min(r5, this.bufferlen - this.bufferpos);
        System.arraycopy(this.buffer, this.bufferpos, r3, r4, r6);
        this.bufferpos += r6;
        return r6;
    L10:
        if (r5 <= this.minChunkLimit) goto L16;
        int r7 = this.instream.read(r3, r4, r5);
        if (r7 <= 0) goto L14;
        this.metrics.incrementBytesTransferred(r7);
    L14:
        return r7;
    L16:
        if (hasBufferedData() == true) goto L20;
        if (fillBuffer() != (-1)) goto L16;
        return -1;
    L20:
        int r8 = Math.min(r5, this.bufferlen - this.bufferpos);
        System.arraycopy(this.buffer, this.bufferpos, r3, r4, r8);
        this.bufferpos += r8;
        return r8;
    }

    @Override // org.apache.http.io.SessionInputBuffer
    public int read(byte[] r3) throws IOException {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return read(r3, 0, r3.length);
    }

    @Override // org.apache.http.io.SessionInputBuffer
    public String readLine() throws IOException {
        CharArrayBuffer r3 = new CharArrayBuffer(64);
        if (readLine(r3) != (-1)) goto L5;
        return null;
    L5:
        return r3.toString();
    }
}
