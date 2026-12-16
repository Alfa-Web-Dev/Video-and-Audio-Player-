package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.io.HttpTransportMetrics;
import cz.msebera.android.httpclient.io.SessionOutputBuffer;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public class LoggingSessionOutputBuffer implements SessionOutputBuffer {
    private final String charset;
    private final SessionOutputBuffer out;
    private final Wire wire;

    public LoggingSessionOutputBuffer(SessionOutputBuffer r3, Wire r4, String r5) {
        this.out = r3;
        this.wire = r4;
        if (r5 != null) goto L6;
        r5 = Consts.ASCII.name();
    L6:
        this.charset = r5;
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.out.getMetrics();
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void write(byte[] r3, int r4, int r5) throws IOException {
        this.out.write(r3, r4, r5);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output(r3, r4, r5);
        return;
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void writeLine(CharArrayBuffer r4) throws IOException {
        this.out.writeLine(r4);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output((new String(r4.buffer(), 0, r4.length()) + "\r\n").getBytes(this.charset));
        return;
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void write(int r3) throws IOException {
        this.out.write(r3);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output(r3);
        return;
    }

    public LoggingSessionOutputBuffer(SessionOutputBuffer r3, Wire r4) {
        this(r3, r4, null);
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void writeLine(String r3) throws IOException {
        this.out.writeLine(r3);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output((r3 + "\r\n").getBytes(this.charset));
        return;
    }

    @Override // cz.msebera.android.httpclient.io.SessionOutputBuffer
    public void write(byte[] r3) throws IOException {
        this.out.write(r3);
        if (this.wire.enabled() == false) goto L6;
        this.wire.output(r3);
        return;
    }
}
