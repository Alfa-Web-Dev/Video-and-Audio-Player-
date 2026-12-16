package cz.msebera.android.httpclient.impl.pool;

import cz.msebera.android.httpclient.HttpClientConnection;
import cz.msebera.android.httpclient.HttpHost;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.pool.PoolEntry;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.SAFE_CONDITIONAL)
public class BasicPoolEntry extends PoolEntry<HttpHost, HttpClientConnection> {
    public BasicPoolEntry(String r3, HttpHost r4, HttpClientConnection r5) {
        super(r3, r4, r5);
    }

    @Override // cz.msebera.android.httpclient.pool.PoolEntry
    public void close() {
        getConnection().close();     // Catch: IOException -> L4
        return;
    }

    @Override // cz.msebera.android.httpclient.pool.PoolEntry
    public boolean isClosed() {
        return !getConnection().isOpen();
    }
}
