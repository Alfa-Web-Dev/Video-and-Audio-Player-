package cz.msebera.android.httpclient.io;

import cz.msebera.android.httpclient.util.CharArrayBuffer;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface SessionOutputBuffer {
    void flush() throws IOException;

    HttpTransportMetrics getMetrics();

    void write(int r3) throws IOException;

    void write(byte[] r3) throws IOException;

    void write(byte[] r3, int r4, int r5) throws IOException;

    void writeLine(CharArrayBuffer r3) throws IOException;

    void writeLine(String r3) throws IOException;
}
