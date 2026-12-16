package cz.msebera.android.httpclient.io;

import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface SessionInputBuffer {
    HttpTransportMetrics getMetrics();

    @Deprecated
    boolean isDataAvailable(int r3) throws IOException;

    int read() throws IOException;

    int read(byte[] r3) throws IOException;

    int read(byte[] r3, int r4, int r5) throws IOException;

    int readLine(CharArrayBuffer r3) throws IOException;

    String readLine() throws IOException;
}
