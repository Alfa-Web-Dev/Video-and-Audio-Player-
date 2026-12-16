package cz.msebera.android.httpclient.impl.io;

import cz.msebera.android.httpclient.params.HttpParams;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class SocketOutputBuffer extends AbstractSessionOutputBuffer {
    public SocketOutputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        Args.notNull(r3, "Socket");
        if (r4 >= 0) goto L6;
        r4 = r3.getSendBufferSize();
    L6:
        if (r4 >= 1024) goto L8;
        r4 = 1024;
    L8:
        init(r3.getOutputStream(), r4, r5);
    }
}
