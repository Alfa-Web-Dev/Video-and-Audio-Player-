package com.loopj.android.http;

import cz.msebera.android.httpclient.client.HttpRequestRetryHandler;
import cz.msebera.android.httpclient.client.methods.CloseableHttpResponse;
import cz.msebera.android.httpclient.client.methods.HttpUriRequest;
import cz.msebera.android.httpclient.impl.client.AbstractHttpClient;
import cz.msebera.android.httpclient.protocol.HttpContext;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.UnknownHostException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class AsyncHttpRequest implements Runnable {
    private boolean cancelIsNotified;
    private final AbstractHttpClient client;
    private final HttpContext context;
    private int executionCount;
    private final AtomicBoolean isCancelled;
    private volatile boolean isFinished;
    private boolean isRequestPreProcessed;
    private final HttpUriRequest request;
    private final ResponseHandlerInterface responseHandler;

    public AsyncHttpRequest(AbstractHttpClient r3, HttpContext r4, HttpUriRequest r5, ResponseHandlerInterface r6) {
        this.isCancelled = new AtomicBoolean();
        this.client = (AbstractHttpClient) Utils.notNull(r3, "client");
        this.context = (HttpContext) Utils.notNull(r4, "context");
        this.request = (HttpUriRequest) Utils.notNull(r5, "request");
        this.responseHandler = (ResponseHandlerInterface) Utils.notNull(r6, "responseHandler");
    }

    private void makeRequest() throws IOException {
        if (isCancelled() == false) goto L6;
        return;
    L6:
        if (this.request.getURI().getScheme() == null) goto L22;
        ResponseHandlerInterface r3 = this.responseHandler;
        if ((r3 instanceof RangeFileAsyncHttpResponseHandler) == false) goto L10;
        ((RangeFileAsyncHttpResponseHandler) r3).updateRequestHeaders(this.request);
    L10:
        CloseableHttpResponse r4 = this.client.execute(this.request, this.context);
        if (isCancelled() == true) goto L24;
        ResponseHandlerInterface r5 = this.responseHandler;
        r5.onPreProcessResponse(r5, r4);
        if (isCancelled() == true) goto L25;
        this.responseHandler.sendResponseMessage(r4);
        if (isCancelled() == false) goto L19;
        return;
    L19:
        ResponseHandlerInterface r6 = this.responseHandler;
        r6.onPostProcessResponse(r6, r4);
        return;
    L25:
        return;
    L24:
        return;
    L22:
        throw new MalformedURLException("No valid URI scheme was provided");
    }

    private void makeRequestWithRetries() throws IOException {
        HttpRequestRetryHandler r3 = this.client.getHttpRequestRetryHandler();
        IOException r4 = null;
        boolean r5 = true;
    L3:
        if (r5 == false) goto L50;
        makeRequest();     // Catch: Exception -> L6 IOException -> L8 NullPointerException -> L16 UnknownHostException -> L22
    L11:
        return;
    L16:
        e = move-exception;
        IOException r6 = new IOException("NPE in HttpClient: " + e.getMessage());     // Catch: Exception -> L6
        int r7 = this.executionCount + 1;     // Catch: Exception -> L20
        this.executionCount = r7;     // Catch: Exception -> L20
        boolean r8 = r3.retryRequest(r6, r7, this.context);     // Catch: Exception -> L20
    L19:
        r5 = r8;
        r4 = r6;
    L30:
        if (r5 == false) goto L3;
        this.responseHandler.sendRetryMessage(this.executionCount);     // Catch: Exception -> L6
    L20:
        e = e;
        r4 = r6;
    L33:
        AsyncHttpClient.log.e("AsyncHttpRequest", "Unhandled exception origin cause", e);
        throw new IOException("Unhandled exception: " + e.getMessage(), r4);
    L6:
        e = e;
    L22:
        e = move-exception;
        r6 = new IOException("UnknownHostException exception: " + e.getMessage(), e);     // Catch: Exception -> L6
        if (this.executionCount <= 0) goto L29;
        int r9 = this.executionCount + 1;     // Catch: Exception -> L20
        this.executionCount = r9;     // Catch: Exception -> L20
        if (r3.retryRequest(e, r9, this.context) == false) goto L29;
        r8 = true;
    L29:
        r8 = false;
    L8:
        e = move-exception;
        if (isCancelled() == true) goto L49;
        int r10 = this.executionCount + 1;     // Catch: Exception -> L14
        this.executionCount = r10;     // Catch: Exception -> L14
        r5 = r3.retryRequest(e, r10, this.context);     // Catch: Exception -> L14
        r4 = e;
    L14:
        e = e;
        r4 = e;
        goto L33
    L49:
        return;
    }

    private synchronized void sendCancelNotification() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.isFinished == false) goto L6;
    L13:
        monitor-exit(this);
        return;
    L6:
        if (this.isCancelled.get() == false) goto L13;
        if (this.cancelIsNotified == true) goto L13;
        this.cancelIsNotified = true;     // Catch: Throwable -> L11
        this.responseHandler.sendCancelMessage();     // Catch: Throwable -> L11
        goto L13
    }

    public boolean cancel(boolean r3) {
        this.isCancelled.set(true);
        this.request.abort();
        return isCancelled();
    }

    public Object getTag() {
        return this.responseHandler.getTag();
    }

    public boolean isCancelled() {
        boolean r3 = this.isCancelled.get();
        if (r3 == false) goto L5;
        sendCancelNotification();
    L5:
        return r3;
    }

    public boolean isDone() {
        if (isCancelled() == false) goto L5;
        return true;
    L5:
        if (this.isFinished == true) goto L11;
        return false;
    L11:
        return true;
    }

    public void onPostProcessRequest(AsyncHttpRequest r3) {
    }

    public void onPreProcessRequest(AsyncHttpRequest r3) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isCancelled() == false) goto L6;
        return;
    L6:
        if (this.isRequestPreProcessed == true) goto L9;
        this.isRequestPreProcessed = true;
        onPreProcessRequest(this);
    L9:
        if (isCancelled() == true) goto L32;
        this.responseHandler.sendStartMessage();
        if (isCancelled() == true) goto L33;
        makeRequestWithRetries();     // Catch: IOException -> L16
    L22:
        if (isCancelled() == true) goto L34;
        this.responseHandler.sendFinishMessage();
        if (isCancelled() == false) goto L27;
        return;
    L27:
        onPostProcessRequest(this);
        this.isFinished = true;
        return;
    L34:
        return;
    L16:
        e = move-exception;
        if (isCancelled() == true) goto L20;
        this.responseHandler.sendFailureMessage(0, null, null, e);
        goto L22
    L20:
        AsyncHttpClient.log.e("AsyncHttpRequest", "makeRequestWithRetries returned error", e);
        goto L22
    L33:
        return;
    }

    public AsyncHttpRequest setRequestTag(Object r3) {
        this.responseHandler.setTag(r3);
        return this;
    }
}
