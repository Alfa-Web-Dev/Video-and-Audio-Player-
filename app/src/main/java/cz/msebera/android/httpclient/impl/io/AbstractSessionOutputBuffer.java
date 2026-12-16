package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.io.BufferInfo;
import cz.msebera.android.httpclient.io.HttpTransportMetrics;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.params.CoreProtocolPNames;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.ByteArrayBuffer;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class AbstractSessionOutputBuffer implements SessionOutputBuffer, BufferInfo {
    private static final byte[] CRLF = null;
    private boolean ascii;
    private ByteBuffer bbuf;
    private ByteArrayBuffer buffer;
    private Charset charset;
    private CharsetEncoder encoder;
    private HttpTransportMetricsImpl metrics;
    private int minChunkLimit;
    private CodingErrorAction onMalformedCharAction;
    private CodingErrorAction onUnmappableCharAction;
    private OutputStream outStream;

    static {
        CRLF = new byte[]{13, 10};
    }

    protected AbstractSessionOutputBuffer(OutputStream r3, int r4, Charset r5, int r6, CodingErrorAction r7, CodingErrorAction r8) {
        Args.notNull(r3, "Input stream");
        Args.notNegative(r4, "Buffer size");
        this.outStream = r3;
        this.buffer = new ByteArrayBuffer(r4);
        if (r5 != null) goto L6;
        r5 = Consts.ASCII;
    L6:
        this.charset = r5;
        this.ascii = r5.equals(Consts.ASCII);
        this.encoder = null;
        if (r6 >= 0) goto L10;
        r6 = 512;
    L10:
        this.minChunkLimit = r6;
        this.metrics = createTransportMetrics();
        if (r7 != null) goto L14;
        r7 = CodingErrorAction.REPORT;
    L14:
        this.onMalformedCharAction = r7;
        if (r8 != null) goto L18;
        r8 = CodingErrorAction.REPORT;
    L18:
        this.onUnmappableCharAction = r8;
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

    private void writeEncoded(CharBuffer r4) throws IOException {
        if (r4.hasRemaining() == true) goto L6;
        return;
    L6:
        if (this.encoder != null) goto L9;
        CharsetEncoder r3 = this.charset.newEncoder();
        this.encoder = r3;
        r3.onMalformedInput(this.onMalformedCharAction);
        this.encoder.onUnmappableCharacter(this.onUnmappableCharAction);
    L9:
        if (this.bbuf != null) goto L11;
        this.bbuf = ByteBuffer.allocate(1024);
    L11:
        this.encoder.reset();
    L13:
        if (r4.hasRemaining() == false) goto L15;
        handleEncodingResult(this.encoder.encode(r4, this.bbuf, true));
        goto L13
    L15:
        handleEncodingResult(this.encoder.flush(this.bbuf));
        this.bbuf.clear();
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int available() {
        return capacity() - length();
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int capacity() {
        return this.buffer.capacity();
    }

    protected HttpTransportMetricsImpl createTransportMetrics() {
        return new HttpTransportMetricsImpl();
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void flush() throws IOException {
        flushBuffer();
        this.outStream.flush();
    }

    protected void flushBuffer() throws IOException {
        int r3 = this.buffer.length();
        if (r3 <= 0) goto L6;
        this.outStream.write(this.buffer.buffer(), 0, r3);
        this.buffer.clear();
        this.metrics.incrementBytesTransferred(r3);
        return;
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.metrics;
    }

    protected void init(OutputStream r3, int r4, HttpParams r5) {
        Args.notNull(r3, "Input stream");
        Args.notNegative(r4, "Buffer size");
        Args.notNull(r5, "HTTP parameters");
        this.outStream = r3;
        this.buffer = new ByteArrayBuffer(r4);
        String r6 = (String) r5.getParameter("http.protocol.element-charset");
        if (r6 == null) goto L5;
        Charset r7 = Charset.forName(r6);
    L6:
        this.charset = r7;
        this.ascii = r7.equals(Consts.ASCII);
        this.encoder = null;
        this.minChunkLimit = r5.getIntParameter("http.connection.min-chunk-limit", 512);
        this.metrics = createTransportMetrics();
        CodingErrorAction r8 = (CodingErrorAction) r5.getParameter(CoreProtocolPNames.HTTP_MALFORMED_INPUT_ACTION);
        if (r8 != null) goto L10;
        r8 = CodingErrorAction.REPORT;
    L10:
        this.onMalformedCharAction = r8;
        CodingErrorAction r9 = (CodingErrorAction) r5.getParameter(CoreProtocolPNames.HTTP_UNMAPPABLE_INPUT_ACTION);
        if (r9 != null) goto L14;
        r9 = CodingErrorAction.REPORT;
    L14:
        this.onUnmappableCharAction = r9;
        return;
    L5:
        r7 = Consts.ASCII;
        goto L6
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
        if (r5 <= this.minChunkLimit) goto L7;
    L14:
        flushBuffer();
        this.outStream.write(r3, r4, r5);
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
        if (this.ascii == false) goto L12;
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
        if (this.ascii == false) goto L15;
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
        if (this.buffer.isFull() == false) goto L5;
        flushBuffer();
    L5:
        this.buffer.append(r3);
    }

    public AbstractSessionOutputBuffer() {
    }
}
