package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.ServiceUnavailableRetryStrategy;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class DefaultServiceUnavailableRetryStrategy implements ServiceUnavailableRetryStrategy {
    private final int maxRetries;
    private final long retryInterval;

    public DefaultServiceUnavailableRetryStrategy(int r3, int r4) {
        Args.positive(r3, "Max retries");
        Args.positive(r4, "Retry interval");
        this.maxRetries = r3;
        this.retryInterval = r4;
    }

    @Override // cz.msebera.android.httpclient.client.ServiceUnavailableRetryStrategy
    public long getRetryInterval() {
        return this.retryInterval;
    }

    @Override // cz.msebera.android.httpclient.client.ServiceUnavailableRetryStrategy
    public boolean retryRequest(HttpResponse r3, int r4, HttpContext r5) {
        if (r4 <= this.maxRetries) goto L5;
        return false;
    L5:
        if (r3.getStatusLine().getStatusCode() != 503) goto L10;
        return true;
    L10:
        return false;
    }

    public DefaultServiceUnavailableRetryStrategy() {
        this(1, 1000);
    }
}
