package org.apache.http.impl.io;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.params.HttpParams;

/* JADX INFO: loaded from: classes7.dex */
public class SocketOutputBuffer extends AbstractSessionOutputBuffer {
    public SocketOutputBuffer(Socket r3, int r4, HttpParams r5) throws IOException {
        if (r3 == null) goto L12;
        if (r4 >= 0) goto L7;
        r4 = r3.getSendBufferSize();
    L7:
        if (r4 >= 1024) goto L9;
        r4 = 1024;
    L9:
        init(r3.getOutputStream(), r4, r5);
        return;
    L12:
        throw new IllegalArgumentException("Socket may not be null");
    }
}
