package cz.msebera.android.httpclient.impl.io;

import com.inmobi.media.core.config.models.AdConfig;
import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.io.BufferInfo;
import cz.msebera.android.httpclient.io.HttpTransportMetrics;
import cz.msebera.android.httpclient.io.SessionInputBuffer;
import cz.msebera.android.httpclient.params.CoreProtocolPNames;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import cz.msebera.android.httpclient.util.ByteArrayBuffer;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class AbstractSessionInputBuffer implements SessionInputBuffer, BufferInfo {
    private boolean ascii;
    private byte[] buffer;
    private int bufferLen;
    private int bufferPos;
    private CharBuffer cbuf;
    private Charset charset;
    private CharsetDecoder decoder;
    private InputStream inStream;
    private ByteArrayBuffer lineBuffer;
    private int maxLineLen;
    private HttpTransportMetricsImpl metrics;
    private int minChunkLimit;
    private CodingErrorAction onMalformedCharAction;
    private CodingErrorAction onUnmappableCharAction;

    public AbstractSessionInputBuffer() {
    }

    private int appendDecoded(CharArrayBuffer r5, ByteBuffer r6) throws IOException {
        int r3 = 0;
        if (r6.hasRemaining() == true) goto L6;
        return 0;
    L6:
        if (this.decoder != null) goto L9;
        CharsetDecoder r4 = this.charset.newDecoder();
        this.decoder = r4;
        r4.onMalformedInput(this.onMalformedCharAction);
        this.decoder.onUnmappableCharacter(this.onUnmappableCharAction);
    L9:
        if (this.cbuf != null) goto L11;
        this.cbuf = CharBuffer.allocate(1024);
    L11:
        this.decoder.reset();
    L13:
        if (r6.hasRemaining() == false) goto L15;
        r3 = r3 + handleDecodingResult(this.decoder.decode(r6, this.cbuf, true), r5, r6);
        goto L13
    L15:
        int r7 = r3 + handleDecodingResult(this.decoder.flush(this.cbuf), r5, r6);
        this.cbuf.clear();
        return r7;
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
        if (this.ascii == false) goto L14;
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
        if (this.ascii == false) goto L12;
        r4.append(this.buffer, r3, r6);
        return r6;
    L12:
        return appendDecoded(r4, ByteBuffer.wrap(this.buffer, r3, r6));
    L5:
        if (this.buffer[r5 - 1] != 13) goto L7;
        r5 = r5 - 1;
        goto L7
    }

    private int locateLF() {
        int r3 = this.bufferPos;
    L4:
        if (r3 >= this.bufferLen) goto L9;
        if (this.buffer[r3] == 10) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r3;
    L9:
        return -1;
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int available() {
        return capacity() - length();
    }

    @Override // cz.msebera.android.httpclient.io.BufferInfo
    public int capacity() {
        return this.buffer.length;
    }

    protected HttpTransportMetricsImpl createTransportMetrics() {
        return new HttpTransportMetricsImpl();
    }

    protected int fillBuffer() throws IOException {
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
        int r8 = this.inStream.read(r7, r6, r7.length - r6);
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

    protected boolean hasBufferedData() {
        if (this.bufferPos >= this.bufferLen) goto L6;
        return true;
    L6:
        return false;
    }

    protected void init(InputStream r3, int r4, HttpParams r5) {
        Args.notNull(r3, "Input stream");
        Args.notNegative(r4, "Buffer size");
        Args.notNull(r5, "HTTP parameters");
        this.inStream = r3;
        this.buffer = new byte[r4];
        this.bufferPos = 0;
        this.bufferLen = 0;
        this.lineBuffer = new ByteArrayBuffer(r4);
        String r6 = (String) r5.getParameter("http.protocol.element-charset");
        if (r6 == null) goto L5;
        Charset r7 = Charset.forName(r6);
    L6:
        this.charset = r7;
        this.ascii = r7.equals(Consts.ASCII);
        this.decoder = null;
        this.maxLineLen = r5.getIntParameter("http.connection.max-line-length", -1);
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
    public int readLine(CharArrayBuffer r8) throws IOException {
        Args.notNull(r8, "Char array buffer");
        boolean r3 = true;
        int r4 = 0;
    L4:
        if (r3 == false) goto L26;
        int r5 = locateLF();
        if (r5 == (-1)) goto L14;
        if (this.lineBuffer.isEmpty() == true) goto L10;
        int r6 = r5 + 1;
        int r7 = this.bufferPos;
        this.lineBuffer.append(this.buffer, r7, r6 - r7);
        this.bufferPos = r6;
    L12:
        r3 = false;
    L20:
        if (this.maxLineLen <= 0) goto L4;
        if (this.lineBuffer.length() < this.maxLineLen) goto L4;
        throw new IOException("Maximum line length limit exceeded");
    L10:
        return lineFromReadBuffer(r8, r5);
    L14:
        if (hasBufferedData() == false) goto L16;
        int r9 = this.bufferLen;
        int r10 = this.bufferPos;
        this.lineBuffer.append(this.buffer, r10, r9 - r10);
        this.bufferPos = this.bufferLen;
    L16:
        r4 = fillBuffer();
        if (r4 != (-1)) goto L20;
    L26:
        if (r4 != (-1)) goto L31;
        if (this.lineBuffer.isEmpty() == false) goto L31;
        return -1;
    L31:
        return lineFromLineBuffer(r8);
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
        int r7 = this.inStream.read(r3, r4, r5);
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
