package com.loopj.android.http;

import android.os.SystemClock;
import cz.msebera.android.httpclient.NoHttpResponseException;
import cz.msebera.android.httpclient.client.HttpRequestRetryHandler;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.HashSet;
import java.util.Iterator;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes5.dex */
class RetryHandler implements HttpRequestRetryHandler {
    private static final HashSet<Class<?>> exceptionBlacklist = null;
    private static final HashSet<Class<?>> exceptionWhitelist = null;
    private final int maxRetries;
    private final int retrySleepTimeMS;

    static {
        HashSet<Class<?>> r3 = new HashSet();
        exceptionWhitelist = r3;
        HashSet<Class<?>> r4 = new HashSet();
        exceptionBlacklist = r4;
        r3.add(NoHttpResponseException.class);
        r3.add(UnknownHostException.class);
        r3.add(SocketException.class);
        r4.add(InterruptedIOException.class);
        r4.add(SSLException.class);
    }

    public RetryHandler(int r3, int r4) {
        this.maxRetries = r3;
        this.retrySleepTimeMS = r4;
    }

    static void addClassToBlacklist(Class<?> r3) {
        exceptionBlacklist.add(r3);
    }

    static void addClassToWhitelist(Class<?> r3) {
        exceptionWhitelist.add(r3);
    }

    protected boolean isInList(HashSet<Class<?>> r3, Throwable r4) {
        Iterator<Class<?>> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        if (r5.next().isInstance(r4) == false) goto L4;
        return true;
    L9:
        return false;
    }

    @Override // cz.msebera.android.httpclient.client.HttpRequestRetryHandler
    public boolean retryRequest(IOException r3, int r4, HttpContext r5) {
        Boolean r6 = (Boolean) r5.getAttribute("http.request_sent");
        if (r6 == null) goto L6;
        r6.booleanValue();
    L6:
        if (r4 <= this.maxRetries) goto L8;
    L7:
        boolean r7 = false;
    L14:
        if (r7 == true) goto L16;
    L18:
        if (r7 == false) goto L21;
        SystemClock.sleep(this.retrySleepTimeMS);
        return r7;
    L21:
        r3.printStackTrace();
        return r7;
    L16:
        if (((HttpUriRequest) r5.getAttribute("http.request")) != null) goto L18;
        return false;
    L8:
        r7 = true;
        if (isInList(exceptionWhitelist, r3) == true) goto L14;
        if (isInList(exceptionBlacklist, r3) == false) goto L14;
        goto L14
    }
}
