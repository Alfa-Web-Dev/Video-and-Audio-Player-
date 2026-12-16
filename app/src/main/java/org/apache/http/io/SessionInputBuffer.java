package org.apache.http.io;

import java.io.IOException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface SessionInputBuffer {
    HttpTransportMetrics getMetrics();

    boolean isDataAvailable(int r3) throws IOException;

    int read() throws IOException;

    int read(byte[] r3) throws IOException;

    int read(byte[] r3, int r4, int r5) throws IOException;

    int readLine(CharArrayBuffer r3) throws IOException;

    String readLine() throws IOException;
}
