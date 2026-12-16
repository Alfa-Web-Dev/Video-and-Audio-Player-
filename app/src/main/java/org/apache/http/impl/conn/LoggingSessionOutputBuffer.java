package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.annotation.Immutable;
import org.apache.http.io.HttpTransportMetrics;
import org.apache.http.io.SessionOutputBuffer;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
@Immutable
public class LoggingSessionOutputBuffer implements SessionOutputBuffer {
    private final String charset;
    private final SessionOutputBuffer out;
    private final Wire wire;

    public LoggingSessionOutputBuffer(SessionOutputBuffer r3, Wire r4, String r5) {
        this.out = r3;
        this.wire = r4;
        if (r5 != null) goto L6;
        r5 = "ASCII";
    L6:
        this.charset = r5;
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.out.getMetrics();
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.out.write(r3, r4, r5);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output(r3, r4, r5);
        return;
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void writeLine(CharArrayBuffer r4) throws IOException {
        this.out.writeLine(r4);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output((new String(r4.buffer(), 0, r4.length()) + "\r\n").getBytes(this.charset));
        return;
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void write(int r3) throws IOException {
        this.out.write(r3);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output(r3);
        return;
    }

    public LoggingSessionOutputBuffer(SessionOutputBuffer r3, Wire r4) {
        this(r3, r4, null);
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void writeLine(String r3) throws IOException {
        this.out.writeLine(r3);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output((r3 + "\r\n").getBytes(this.charset));
        return;
    }

    @Override // org.apache.http.io.SessionOutputBuffer
    public void write(byte[] r3) throws IOException {
        this.out.write(r3);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output(r3);
        return;
    }
}
