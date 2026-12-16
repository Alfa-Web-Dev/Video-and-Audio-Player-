package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface EofSensorWatcher {
    boolean eofDetected(InputStream r3) throws IOException;

    boolean streamAbort(InputStream r3) throws IOException;

    boolean streamClosed(InputStream r3) throws IOException;
}
