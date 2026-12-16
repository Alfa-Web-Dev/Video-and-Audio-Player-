package com.mbridge.msdk.foundation.download.resource.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public interface DownloadFileOutputStream {
    void close() throws IOException;

    void flushAndSync() throws IOException;

    void seek(long r3) throws IOException, IllegalAccessException;

    void setLength(long r3) throws IOException, IllegalAccessException;

    void write(byte[] r3, int r4, int r5) throws IOException;
}
