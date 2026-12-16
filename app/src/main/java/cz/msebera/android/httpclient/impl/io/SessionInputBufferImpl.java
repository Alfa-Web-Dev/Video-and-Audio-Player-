package cz.msebera.android.httpclient.impl.io;

import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.MessageConstraintException;
import cz.msebera.android.httpclient.config.MessageConstraints;
import cz.msebera.android.httpclient.io.BufferInfo;
import cz.msebera.android.httpclient.io.HttpTransportMetrics;
import cz.msebera.android.httpclient.io.SessionInputBuffer;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.Asserts;
import cz.msebera.android.httpclient.util.ByteArrayBuffer;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* JADX INFO: loaded from: classes6.dex */
public class SessionInputBufferImpl implements SessionInputBuffer, BufferInfo {
    private final byte[] buffer;
    private int bufferLen;
    private int bufferPos;
    private CharBuffer cbuf;
    private final MessageConstraints constraints;
    private final CharsetDecoder decoder;
    private InputStream inStream;
    private final ByteArrayBuffer lineBuffer;
    private final HttpTransportMetricsImpl metrics;
    private final int minChunkLimit;

    public SessionInputBufferImpl(HttpTransportMetricsImpl r3, int r4, int r5, MessageConstraints r6, CharsetDecoder r7) {
        Args.notNull(r3, "HTTP transport metrcis");
        Args.positive(r4, "Buffer size");
        this.metrics = r3;
        this.buffer = new byte[r4];
        this.bufferPos = 0;
        this.bufferLen = 0;
        if (r5 >= 0) goto L6;
        r5 = 512;
    L6:
        this.minChunkLimit = r5;
        if (r6 != null) goto L10;
        r6 = MessageConstraints.DEFAULT;
    L10:
        this.constraints = r6;
        this.lineBuffer = new ByteArrayBuffer(r4);
        this.decoder = r7;
    }

    private int appendDecoded(CharArrayBuffer r5, ByteBuffer r6) throws IOException {
        int r3 = 0;
        if (r6.hasRemaining() == true) goto L6;
        return 0;
    L6:
        if (this.cbuf != null) goto L8;
        this.cbuf = CharBuffer.allocate(1024);
    L8:
        this.decoder.reset();
    L10:
        if (r6.hasRemaining() == false) goto L12;
        r3 = r3 + handleDecodingResult(this.decoder.decode(r6, this.cbuf, true), r5, r6);
        goto L10
    L12:
        int r4 = r3 + handleDecodingResult(this.decoder.flush(this.cbuf), r5, r6);
        this.cbuf.clear();
        return r4;
    }

    private int handleDecodingResult(CoderResult r3, CharArrayBuffer r4, ByteBuffer r5) throws IOException {
        if (r3.isError() == false) goto L5;
        r3.throwException();
    L5:
        this.cbuf.flip();
        int r6 = this.cbuf.remaining();
    L7:
        if (this.cbuf.hasRemaining() == false) goto L9;
        r4.append(this.cbuf.get());
        goto L7
    L9:
        this.cbuf.compact();
        return r6;
    }

    private int lineFromLineBuffer(CharArrayBuffer r4) throws IOException {
        int r3 = this.lineBuffer.length();
        if (r3 <= 0) goto L12;
        if (this.lineBuffer.byteAt(r3 - 1) != 10) goto L7;
        r3 = r3 - 1;
    L7:
        if (r3 <= 0) goto L12;
        if (this.lineBuffer.byteAt(r3 - 1) != 13) goto L12;
        r3 = r3 - 1;
    L12:
        if (this.decoder != null) goto L14;
        r4.append(this.lineBuffer, 0, r3);
    L15:
        this.lineBuffer.clear();
        return r3;
    L14:
        r3 = appendDecoded(r4, ByteBuffer.wrap(this.lineBuffer.buffer(), 0, r3));
        goto L15
    }

    private int lineFromReadBuffer(CharArrayBuffer r4, int r5) throws IOException {
        int r3 = this.bufferPos;
        this.bufferPos = r5 + 1;
        if (r5 > r3) goto L5;
    L7:
        int r6 = r5 - r3;
        if (this.decoder != null) goto L12;
        r4.append(this.buffer, r3, r6);
        return r6;
    L12:
        return appendDecoded(r4, ByteBuffer.wrap(this.buffer, r3, r6));
    L5:
        if (this.buffer[r5 - 1] != 13) goto L7;
        r5 = r5 - 1;
        goto L7
    }

    private int streamRead(byte[] r3, int r4, int r5) throws IOException {
        Asserts.notNull(this.inStream, "Input stream");
        return this.inStream.read(r3, r4, r5);
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int available() {
        return capacity() - length();
    }

    public void bind(InputStream r3) {
        this.inStream = r3;
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int capacity() {
        return this.buffer.length;
    }

    public void clear() {
        this.bufferPos = 0;
        this.bufferLen = 0;
    }

    public int fillBuffer() throws IOException {
        int r3 = this.bufferPos;
        if (r3 <= 0) goto L8;
        int r4 = this.bufferLen - r3;
        if (r4 <= 0) goto L7;
        byte[] r5 = this.buffer;
        System.arraycopy(r5, r3, r5, 0, r4);
    L7:
        this.bufferPos = 0;
        this.bufferLen = r4;
    L8:
        int r6 = this.bufferLen;
        byte[] r7 = this.buffer;
        int r8 = streamRead(r7, r6, r7.length - r6);
        if (r8 != (-1)) goto L11;
        return -1;
    L11:
        this.bufferLen = r6 + r8;
        this.metrics.incrementBytesTransferred(r8);
        return r8;
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.metrics;
    }

    public boolean hasBufferedData() {
        if (this.bufferPos >= this.bufferLen) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isBound() {
        if (this.inStream == null) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public boolean isDataAvailable(int r3) throws IOException {
        return hasBufferedData();
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int length() {
        return this.bufferLen - this.bufferPos;
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int read() throws IOException {
    L3:
        if (hasBufferedData() == true) goto L7;
        if (fillBuffer() != (-1)) goto L3;
        return -1;
    L7:
        byte[] r3 = this.buffer;
        int r4 = this.bufferPos;
        this.bufferPos = r4 + 1;
        return r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int readLine(CharArrayBuffer r9) throws IOException {
        Args.notNull(r9, "Char array buffer");
        int r3 = this.constraints.getMaxLineLength();
        boolean r4 = true;
        int r5 = 0;
    L4:
        if (r4 == false) goto L36;
        int r6 = this.bufferPos;
    L7:
        if (r6 >= this.bufferLen) goto L12;
        if (this.buffer[r6] == 10) goto L13;
        r6 = r6 + 1;
    L13:
        if (r3 <= 0) goto L23;
        int r7 = this.lineBuffer.length();
        if (r6 < 0) goto L17;
        int r8 = r6;
    L19:
        if (((r7 + r8) - this.bufferPos) < r3) goto L23;
        throw new MessageConstraintException("Maximum line length limit exceeded");
    L17:
        r8 = this.bufferLen;
    L23:
        if (r6 != (-1)) goto L25;
        if (hasBufferedData() == false) goto L33;
        int r10 = this.bufferLen;
        int r11 = this.bufferPos;
        this.lineBuffer.append(this.buffer, r11, r10 - r11);
        this.bufferPos = this.bufferLen;
    L33:
        r5 = fillBuffer();
        if (r5 != (-1)) goto L4;
    L29:
        r4 = false;
        goto L4
    L25:
        if (this.lineBuffer.isEmpty() == true) goto L27;
        int r12 = r6 + 1;
        int r13 = this.bufferPos;
        this.lineBuffer.append(this.buffer, r13, r12 - r13);
        this.bufferPos = r12;
        goto L29
    L27:
        return lineFromReadBuffer(r9, r6);
    L12:
        r6 = -1;
        goto L13
    L36:
        if (r5 != (-1)) goto L41;
        if (this.lineBuffer.isEmpty() == false) goto L41;
        return -1;
    L41:
        return lineFromLineBuffer(r9);
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int read(byte[] r3, int r4, int r5) throws IOException {
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (hasBufferedData() == false) goto L10;
        int r6 = Math.min(r5, this.bufferLen - this.bufferPos);
        System.arraycopy(this.buffer, this.bufferPos, r3, r4, r6);
        this.bufferPos += r6;
        return r6;
    L10:
        if (r5 <= this.minChunkLimit) goto L16;
        int r7 = streamRead(r3, r4, r5);
        if (r7 <= 0) goto L14;
        this.metrics.incrementBytesTransferred(r7);
    L14:
        return r7;
    L16:
        if (hasBufferedData() == true) goto L20;
        if (fillBuffer() != (-1)) goto L16;
        return -1;
    L20:
        int r8 = Math.min(r5, this.bufferLen - this.bufferPos);
        System.arraycopy(this.buffer, this.bufferPos, r3, r4, r8);
        this.bufferPos += r8;
        return r8;
    }

    public SessionInputBufferImpl(HttpTransportMetricsImpl r7, int r8) {
        this(r7, r8, r8, null, null);
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int read(byte[] r3) throws IOException {
        if (r3 != null) goto L6;
        return 0;
    L6:
        return read(r3, 0, r3.length);
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public String readLine() throws IOException {
        CharArrayBuffer r3 = new CharArrayBuffer(64);
        if (readLine(r3) != (-1)) goto L5;
        return null;
    L5:
        return r3.toString();
    }
}
