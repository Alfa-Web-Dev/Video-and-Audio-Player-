package cz.msebera.android.httpclient.impl.conn;

import cz.msebera.android.httpclient.Consts;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.io.EofSensor;
import cz.msebera.android.httpclient.io.HttpTransportMetrics;
import cz.msebera.android.httpclient.io.SessionInputBuffer;
import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
@Deprecated
public class LoggingSessionInputBuffer implements SessionInputBuffer, EofSensor {
    private final String charset;
    private final EofSensor eofSensor;
    private final SessionInputBuffer in;
    private final Wire wire;

    public LoggingSessionInputBuffer(SessionInputBuffer r3, Wire r4, String r5) {
        this.in = r3;
        if ((r3 instanceof EofSensor) == false) goto L5;
        EofSensor r6 = (EofSensor) r3;
    L6:
        this.eofSensor = r6;
        this.wire = r4;
        if (r5 != null) goto L10;
        r5 = Consts.ASCII.name();
    L10:
        this.charset = r5;
        return;
    L5:
        r6 = null;
        goto L6
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public HttpTransportMetrics getMetrics() {
        return this.in.getMetrics();
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public boolean isDataAvailable(int r3) throws IOException {
        return this.in.isDataAvailable(r3);
    }

    @Override // cz.msebera.android.httpclient.io.EofSensor
    public boolean isEof() {
        EofSensor r3 = this.eofSensor;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.isEof();
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int read(byte[] r3, int r4, int r5) throws IOException {
        int r6 = this.in.read(r3, r4, r5);
        if (this.wire.enabled() == false) goto L6;
        if (r6 <= 0) goto L6;
        this.wire.input(r3, r4, r6);
    L6:
        return r6;
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public String readLine() throws IOException {
        String r3 = this.in.readLine();
        if (this.wire.enabled() == false) goto L6;
        if (r3 == null) goto L6;
        this.wire.input((r3 + "\r\n").getBytes(this.charset));
    L6:
        return r3;
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int read() throws IOException {
        int r3 = this.in.read();
        if (this.wire.enabled() == true) goto L5;
    L7:
        return r3;
    L5:
        if (r3 == (-1)) goto L7;
        this.wire.input(r3);
        goto L7
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int readLine(CharArrayBuffer r4) throws IOException {
        int r3 = this.in.readLine(r4);
        if (this.wire.enabled() == false) goto L6;
        if (r3 < 0) goto L6;
        this.wire.input((new String(r4.buffer(), r4.length() - r3, r3) + "\r\n").getBytes(this.charset));
    L6:
        return r3;
    }

    public LoggingSessionInputBuffer(SessionInputBuffer r3, Wire r4) {
        this(r3, r4, null);
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public int read(byte[] r4) throws IOException {
        int r3 = this.in.read(r4);
        if (this.wire.enabled() == false) goto L6;
        if (r3 <= 0) goto L6;
        this.wire.input(r4, 0, r3);
    L6:
        return r3;
    }
}
