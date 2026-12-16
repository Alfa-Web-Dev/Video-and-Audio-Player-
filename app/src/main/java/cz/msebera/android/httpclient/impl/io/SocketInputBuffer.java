package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.io.EofSensor;
import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class SocketInputBuffer extends AbstractSessionInputBuffer implements EofSensor {
    private boolean eof;
    private final Socket socket;

    public SocketInputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        Args.notNull(r3, "Socket");
        this.socket = r3;
        this.eof = false;
        if (r4 >= 0) goto L6;
        r4 = r3.getReceiveBufferSize();
    L6:
        if (r4 >= 1024) goto L8;
        r4 = 1024;
    L8:
        init(r3.getInputStream(), r4, r5);
    }

    @Override // cz.msebera.android.httpclient.impl.io.AbstractSessionInputBuffer
    protected int fillBuffer() throws IOException {
        int r3 = super.fillBuffer();
        if (r3 != (-1)) goto L5;
        boolean r4 = true;
    L6:
        this.eof = r4;
        return r3;
    L5:
        r4 = false;
        goto L6
    }

    @Override // cz.msebera.android.httpclient.io.SessionInputBuffer
    public boolean isDataAvailable(int r3) throws IOException {
        boolean r4 = hasBufferedData();
        if (r4 == true) goto L11;
        int r5 = this.socket.getSoTimeout();
        this.socket.setSoTimeout(r3);     // Catch: Throwable -> L8
        fillBuffer();     // Catch: Throwable -> L8
        boolean r6 = hasBufferedData();     // Catch: Throwable -> L8
        this.socket.setSoTimeout(r5);
        return r6;
    L8:
        th = move-exception;
        this.socket.setSoTimeout(r5);
        throw th;
    L11:
        return r4;
    }

    @Override // cz.msebera.android.httpclient.io.EofSensor
    public boolean isEof() {
        return this.eof;
    }
}
