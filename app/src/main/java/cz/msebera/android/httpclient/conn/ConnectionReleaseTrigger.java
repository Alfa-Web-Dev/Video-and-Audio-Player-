package cz.msebera.android.httpclient.conn;

import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public interface ConnectionReleaseTrigger {
    void abortConnection() throws IOException;

    void releaseConnection() throws IOException;
}
