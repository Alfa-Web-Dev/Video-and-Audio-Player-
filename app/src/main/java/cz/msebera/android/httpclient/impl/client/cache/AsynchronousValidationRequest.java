package cz.msebera.android.httpclient.impl.client.cache;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpException;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.client.cache.HttpCacheEntry;
import cz.msebera.android.httpclient.client.methods.CloseableHttpResponse;
import cz.msebera.android.httpclient.client.methods.HttpExecutionAware;
import cz.msebera.android.httpclient.client.methods.HttpRequestWrapper;
import cz.msebera.android.httpclient.client.protocol.HttpClientContext;
import cz.msebera.android.httpclient.conn.routing.HttpRoute;
import cz.msebera.android.httpclient.extras.HttpClientAndroidLog;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class AsynchronousValidationRequest implements Runnable {
    private final HttpCacheEntry cacheEntry;
    private final CachingExec cachingExec;
    private final int consecutiveFailedAttempts;
    private final HttpClientContext context;
    private final HttpExecutionAware execAware;
    private final String identifier;
    public HttpClientAndroidLog log;
    private final AsynchronousValidator parent;
    private final HttpRequestWrapper request;
    private final HttpRoute route;

    AsynchronousValidationRequest(AsynchronousValidator r3, CachingExec r4, HttpRoute r5, HttpRequestWrapper r6, HttpClientContext r7, HttpExecutionAware r8, HttpCacheEntry r9, String r10, int r11) {
        this.log = new HttpClientAndroidLog(getClass());
        this.parent = r3;
        this.cachingExec = r4;
        this.route = r5;
        this.request = r6;
        this.context = r7;
        this.execAware = r8;
        this.cacheEntry = r9;
        this.identifier = r10;
        this.consecutiveFailedAttempts = r11;
    }

    private boolean isNotServerError(int r3) {
        if (r3 >= 500) goto L6;
        return true;
    L6:
        return false;
    }

    private boolean isNotStale(HttpResponse r6) {
        Header[] r7 = r6.getHeaders("Warning");
        if (r7 == null) goto L13;
        int r3 = r7.length;
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L18;
        String r5 = r7[r4].getValue();
        if (r5.startsWith("110") == true) goto L12;
        if (r5.startsWith("111") == true) goto L12;
        r4 = r4 + 1;
    L12:
        return false;
    L18:
        return true;
    L13:
        return true;
    }

    private boolean revalidateCacheEntry() {
        CloseableHttpResponse r3 = this.cachingExec.revalidateCacheEntry(this.route, this.request, this.context, this.execAware, this.cacheEntry);     // Catch: RuntimeException -> L14 HttpException -> L16 IOException -> L18
    L9:
        th = move-exception;
        r3.close();     // Catch: RuntimeException -> L14 HttpException -> L16 IOException -> L18
        throw th;     // Catch: RuntimeException -> L14 HttpException -> L16 IOException -> L18
    L5:
        if (isNotServerError(r3.getStatusLine().getStatusCode()) == false) goto L11;
        if (isNotStale(r3) == false) goto L11;
        boolean r4 = true;
    L12:
        r3.close();     // Catch: RuntimeException -> L14 HttpException -> L16 IOException -> L18
        return r4;
    L11:
        r4 = false;
    L16:
        e = move-exception;
        this.log.error("HTTP protocol exception during asynchronous revalidation", e);
        return false;
    L18:
        e = move-exception;
        this.log.debug("Asynchronous revalidation failed due to I/O error", e);
        return false;
    L14:
        e = move-exception;
        this.log.error("RuntimeException thrown during asynchronous revalidation: " + e);
        return false;
    }

    public int getConsecutiveFailedAttempts() {
        return this.consecutiveFailedAttempts;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    @Override // java.lang.Runnable
    public void run() {
    L5:
        th = move-exception;
        this.parent.markComplete(this.identifier);
        throw th;
    L3:
        if (revalidateCacheEntry() == false) goto L7;
        this.parent.jobSuccessful(this.identifier);     // Catch: Throwable -> L5
    L8:
        this.parent.markComplete(this.identifier);
        return;
    L7:
        this.parent.jobFailed(this.identifier);     // Catch: Throwable -> L5
        goto L8
    }
}
