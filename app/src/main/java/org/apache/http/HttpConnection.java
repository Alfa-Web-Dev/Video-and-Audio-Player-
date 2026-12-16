package org.apache.http;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public interface HttpConnection {
    void close() throws IOException;

    HttpConnectionMetrics getMetrics();

    int getSocketTimeout();

    boolean isOpen();

    boolean isStale();

    void setSocketTimeout(int r3);

    void shutdown() throws IOException;
}
