package cz.msebera.android.httpclient.impl.client;

import cz.msebera.android.httpclient.HttpEntityEnclosingRequest;
import cz.msebera.android.httpclient.HttpRequest;
import cz.msebera.android.httpclient.annotation.Contract;
import cz.msebera.android.httpclient.annotation.ThreadingBehavior;
import cz.msebera.android.httpclient.client.HttpRequestRetryHandler;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.client.protocol.HttpClientContext;
import cz.msebera.android.httpclient.protocol.HttpContext;
import cz.msebera.android.httpclient.util.Args;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes6.dex */
@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class DefaultHttpRequestRetryHandler implements HttpRequestRetryHandler {
    public static final DefaultHttpRequestRetryHandler INSTANCE = null;
    private final Set<Class<? extends IOException>> nonRetriableClasses;
    private final boolean requestSentRetryEnabled;
    private final int retryCount;

    static {
        INSTANCE = new DefaultHttpRequestRetryHandler();
    }

    protected DefaultHttpRequestRetryHandler(int r3, boolean r4, Collection<Class<? extends IOException>> r5) {
        this.retryCount = r3;
        this.requestSentRetryEnabled = r4;
        this.nonRetriableClasses = new HashSet();
        Iterator<Class<? extends IOException>> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        Class<? extends IOException> r7 = r6.next();
        this.nonRetriableClasses.add(r7);
        goto L4
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    protected boolean handleAsIdempotent(HttpRequest r3) {
        return !(r3 instanceof HttpEntityEnclosingRequest);
    }

    public boolean isRequestSentRetryEnabled() {
        return this.requestSentRetryEnabled;
    }

    @Deprecated
    protected boolean requestIsAborted(HttpRequest r3) {
        if ((r3 instanceof RequestWrapper) == false) goto L6;
        r3 = ((RequestWrapper) r3).getOriginal();
    L6:
        if ((r3 instanceof HttpUriRequest) == true) goto L8;
        return false;
    L8:
        if (((HttpUriRequest) r3).isAborted() == false) goto L13;
        return true;
    L13:
        return false;
    }

    @Override // cz.msebera.android.httpclient.client.HttpRequestRetryHandler
    public boolean retryRequest(IOException r3, int r4, HttpContext r5) {
        Args.notNull(r3, "Exception parameter");
        Args.notNull(r5, "HTTP context");
        if (r4 <= this.retryCount) goto L6;
        return false;
    L6:
        if (this.nonRetriableClasses.contains(r3.getClass()) == false) goto L8;
        return false;
    L8:
        Iterator<Class<? extends IOException>> r6 = this.nonRetriableClasses.iterator();
    L10:
        if (r6.hasNext() == false) goto L14;
        if (r6.next().isInstance(r3) == false) goto L10;
        return false;
    L14:
        HttpClientContext r7 = HttpClientContext.adapt(r5);
        HttpRequest r8 = r7.getRequest();
        if (requestIsAborted(r8) == false) goto L18;
        return false;
    L18:
        if (handleAsIdempotent(r8) == false) goto L21;
        return true;
    L21:
        if (r7.isRequestSent() == true) goto L23;
    L26:
        return true;
    L23:
        if (this.requestSentRetryEnabled == true) goto L26;
        return false;
    }

    public DefaultHttpRequestRetryHandler(int r5, boolean r6) {
        this(r5, r6, Arrays.asList(new Class[]{InterruptedIOException.class, UnknownHostException.class, ConnectException.class, SSLException.class}));
    }

    public DefaultHttpRequestRetryHandler() {
        this(3, false);
    }
}
