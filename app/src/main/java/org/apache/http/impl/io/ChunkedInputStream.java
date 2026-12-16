package org.apache.http.impl.io;

import java.io.IOException;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpException;
import org.apache.http.MalformedChunkCodingException;
import org.apache.http.TruncatedChunkException;
import org.apache.http.io.BufferInfo;
import org.apache.http.io.SessionInputBuffer;
import org.apache.http.util.CharArrayBuffer;
import org.apache.http.util.ExceptionUtils;

/* JADX INFO: loaded from: classes7.dex */
public class ChunkedInputStream extends InputStream {
    private static final int BUFFER_SIZE = 2048;
    private static final int CHUNK_CRLF = 3;
    private static final int CHUNK_DATA = 2;
    private static final int CHUNK_LEN = 1;
    private final CharArrayBuffer buffer;
    private int chunkSize;
    private boolean closed;
    private boolean eof;
    private Header[] footers;
    private final SessionInputBuffer in;
    private int pos;
    private int state;

    public ChunkedInputStream(SessionInputBuffer r3) {
        this.eof = false;
        this.closed = false;
        this.footers = new Header[0];
        if (r3 == null) goto L7;
        this.in = r3;
        this.pos = 0;
        this.buffer = new CharArrayBuffer(16);
        this.state = 1;
        return;
    L7:
        throw new IllegalArgumentException("Session input buffer may not be null");
    }

    private int getChunkSize() throws IOException {
        int r3 = this.state;
        if (r3 != 1) goto L5;
    L16:
        this.buffer.clear();
        if (this.in.readLine(this.buffer) != (-1)) goto L19;
        return 0;
    L19:
        int r4 = this.buffer.indexOf(59);
        if (r4 >= 0) goto L26;
        r4 = this.buffer.length();
    L26:
        return Integer.parseInt(this.buffer.substringTrimmed(0, r4), 16);
    L25:
        throw new MalformedChunkCodingException("Bad chunk header");
    L5:
        if (r3 != 3) goto L15;
        this.buffer.clear();
        if (this.in.readLine(this.buffer) != (-1)) goto L10;
        return 0;
    L10:
        if (this.buffer.isEmpty() == false) goto L13;
        this.state = 1;
        goto L16
    L13:
        throw new MalformedChunkCodingException("Unexpected content at the end of chunk");
    L15:
        throw new IllegalStateException("Inconsistent codec state");
    }

    private void nextChunk() throws IOException {
        int r3 = getChunkSize();
        this.chunkSize = r3;
        if (r3 < 0) goto L9;
        this.state = 2;
        this.pos = 0;
        if (r3 != 0) goto L10;
        this.eof = true;
        parseTrailerHeaders();
        return;
    L10:
        return;
    L9:
        throw new MalformedChunkCodingException("Negative chunk size");
    }

    private void parseTrailerHeaders() throws IOException {
        this.footers = AbstractMessageParser.parseHeaders(this.in, -1, -1, null);     // Catch: HttpException -> L4
        return;
    L4:
        e = move-exception;
        StringBuffer r3 = new StringBuffer();
        r3.append("Invalid footer: ");
        r3.append(e.getMessage());
        MalformedChunkCodingException r4 = new MalformedChunkCodingException(r3.toString());
        ExceptionUtils.initCause(r4, e);
        throw r4;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        SessionInputBuffer r3 = this.in;
        if ((r3 instanceof BufferInfo) == true) goto L5;
        return 0;
    L5:
        return Math.min(((BufferInfo) r3).length(), this.chunkSize - this.pos);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == false) goto L18;
        return;
    L18:
    L11:
        th = move-exception;
        this.eof = true;
        this.closed = true;
        throw th;
    L6:
        if (this.eof == true) goto L13;
        byte[] r3 = new byte[2048];     // Catch: Throwable -> L11
    L8:
        if (read(r3) >= 0) goto L8;
    L13:
        this.eof = true;
        this.closed = true;
    }

    public Header[] getFooters() {
        return (Header[]) this.footers.clone();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.closed == true) goto L19;
        if (this.eof == false) goto L8;
        return -1;
    L8:
        if (this.state == 2) goto L12;
        nextChunk();
        if (this.eof == false) goto L12;
        return -1;
    L12:
        int r3 = this.in.read();
        if (r3 == (-1)) goto L17;
        int r4 = this.pos + 1;
        this.pos = r4;
        if (r4 < this.chunkSize) goto L17;
        this.state = 3;
    L17:
        return r3;
    L19:
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] r4, int r5, int r6) throws IOException {
        if (this.closed == true) goto L21;
        if (this.eof == false) goto L8;
        return -1;
    L8:
        if (this.state == 2) goto L12;
        nextChunk();
        if (this.eof == false) goto L12;
        return -1;
    L12:
        int r7 = Math.min(r6, this.chunkSize - this.pos);
        int r8 = this.in.read(r4, r5, r7);
        if (r8 == (-1)) goto L18;
        int r9 = this.pos + r8;
        this.pos = r9;
        if (r9 < this.chunkSize) goto L17;
        this.state = 3;
    L17:
        return r8;
    L18:
        this.eof = true;
        StringBuffer r10 = new StringBuffer();
        r10.append("Truncated chunk ( expected size: ");
        r10.append(this.chunkSize);
        r10.append("; actual size: ");
        r10.append(this.pos);
        r10.append(")");
        throw new TruncatedChunkException(r10.toString());
    L21:
        throw new IOException("Attempted read from closed stream.");
    }

    @Override // java.io.InputStream
    public int read(byte[] r3) throws IOException {
        return read(r3, 0, r3.length);
    }
}
