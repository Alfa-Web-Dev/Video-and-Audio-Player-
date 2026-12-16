package cz.msebera.android.httpclient.conn;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public interface EofSensorWatcher {
    boolean eofDetected(InputStream r3) throws IOException;

    boolean streamAbort(InputStream r3) throws IOException;

    boolean streamClosed(InputStream r3) throws IOException;
}
