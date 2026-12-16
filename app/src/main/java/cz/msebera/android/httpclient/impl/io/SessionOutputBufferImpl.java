package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.io.BufferInfo;
import cz.msebera.android.httpclient.io.HttpTransportMetrics;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import cz.msebera.android.httpclient.util.ByteArrayBuffer;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: classes6.dex */
public class SessionOutputBufferImpl implements SessionOutputBuffer, BufferInfo {
    private static final byte[] CRLF = null;
    private ByteBuffer bbuf;
    private final ByteArrayBuffer buffer;
    private final CharsetEncoder encoder;
    private final int fragementSizeHint;
    private final HttpTransportMetricsImpl metrics;
    private OutputStream outStream;

    static {
        CRLF = new byte[]{13, 10};
    }

    public SessionOutputBufferImpl(HttpTransportMetricsImpl r3, int r4, int r5, CharsetEncoder r6) {
        Args.positive(r4, "Buffer size");
        Args.notNull(r3, "HTTP transport metrcis");
        this.metrics = r3;
        this.buffer = new ByteArrayBuffer(r4);
        if (r5 >= 0) goto L6;
        r5 = 0;
    L6:
        this.fragementSizeHint = r5;
        this.encoder = r6;
    }

    private void flushBuffer() throws IOException {
        int r3 = this.buffer.length();
        if (r3 <= 0) goto L6;
        streamWrite(this.buffer.buffer(), 0, r3);
        this.buffer.clear();
        this.metrics.incrementBytesTransferred(r3);
        return;
    }

    private void flushStream() throws IOException {
        OutputStream r3 = this.outStream;
        if (r3 == null) goto L6;
        r3.flush();
        return;
    }

    private void handleEncodingResult(CoderResult r3) throws IOException {
        if (r3.isError() == false) goto L5;
        r3.throwException();
    L5:
        this.bbuf.flip();
    L7:
        if (this.bbuf.hasRemaining() == false) goto L9;
        write(this.bbuf.get());
        goto L7
    L9:
        this.bbuf.compact();
    }

    private void streamWrite(byte[] r3, int r4, int r5) throws IOException {
        Asserts.notNull(this.outStream, "Output stream");
        this.outStream.write(r3, r4, r5);
    }

    private void writeEncoded(CharBuffer r4) throws IOException {
        if (r4.hasRemaining() == true) goto L6;
        return;
    L6:
        if (this.bbuf != null) goto L8;
        this.bbuf = ByteBuffer.allocate(1024);
    L8:
        this.encoder.reset();
    L10:
        if (r4.hasRemaining() == false) goto L12;
        handleEncodingResult(this.encoder.encode(r4, this.bbuf, true));
        goto L10
    L12:
        handleEncodingResult(this.encoder.flush(this.bbuf));
        this.bbuf.clear();
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int available() {
        return capacity() - length();
    }

    public void bind(OutputStream r3) {
        this.outStream = r3;
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int capacity() {
        return this.buffer.capacity();
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void flush() throws IOException {
        flushBuffer();
        flushStream();
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.metrics;
    }

    public boolean isBound() {
        if (this.outStream == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int length() {
        return this.buffer.length();
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void write(byte[] r3, int r4, int r5) throws IOException {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r5 <= this.fragementSizeHint) goto L7;
    L14:
        flushBuffer();
        streamWrite(r3, r4, r5);
        this.metrics.incrementBytesTransferred(r5);
        return;
    L7:
        if (r5 > this.buffer.capacity()) goto L14;
        if (r5 <= (this.buffer.capacity() - this.buffer.length())) goto L12;
        flushBuffer();
    L12:
        this.buffer.append(r3, r4, r5);
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void writeLine(String r3) throws IOException {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.length() > 0) goto L7;
    L13:
        write(CRLF);
        return;
    L7:
        if (this.encoder != null) goto L12;
        int r4 = 0;
    L10:
        if (r4 >= r3.length()) goto L13;
        write(r3.charAt(r4));
        r4 = r4 + 1;
        goto L10
    L12:
        writeEncoded(CharBuffer.wrap(r3));
        goto L13
    }

    public SessionOutputBufferImpl(HttpTransportMetricsImpl r3, int r4) {
        this(r3, r4, r4, null);
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void write(byte[] r3) throws IOException {
        if (r3 != null) goto L4;
        return;
    L4:
        write(r3, 0, r3.length);
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void writeLine(CharArrayBuffer r5) throws IOException {
        if (r5 != null) goto L4;
        return;
    L4:
        int r3 = 0;
        if (this.encoder != null) goto L15;
        int r4 = r5.length();
    L7:
        if (r4 <= 0) goto L16;
        int r6 = Math.min(this.buffer.capacity() - this.buffer.length(), r4);
        if (r6 <= 0) goto L12;
        this.buffer.append(r5, r3, r6);
    L12:
        if (this.buffer.isFull() == false) goto L14;
        flushBuffer();
    L14:
        r3 = r3 + r6;
        r4 = r4 - r6;
    L16:
        write(CRLF);
        return;
    L15:
        writeEncoded(CharBuffer.wrap(r5.buffer(), 0, r5.length()));
        goto L16
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void write(int r3) throws IOException {
        if (this.fragementSizeHint > 0) goto L5;
        flushBuffer();
        this.outStream.write(r3);
        return;
    L5:
        if (this.buffer.isFull() == false) goto L7;
        flushBuffer();
    L7:
        this.buffer.append(r3);
    }
}
