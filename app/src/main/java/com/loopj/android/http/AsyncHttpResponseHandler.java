package com.loopj.android.http;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpResponse;
import cz.msebera.android.httpclient.StatusLine;
import cz.msebera.android.httpclient.client.HttpResponseException;
import cz.msebera.android.httpclient.util.ByteArrayBuffer;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AsyncHttpResponseHandler implements ResponseHandlerInterface {
    protected static final int BUFFER_SIZE = 4096;
    protected static final int CANCEL_MESSAGE = 6;
    public static final String DEFAULT_CHARSET = "UTF-8";
    protected static final int FAILURE_MESSAGE = 1;
    protected static final int FINISH_MESSAGE = 3;
    private static final String LOG_TAG = "AsyncHttpRH";
    protected static final int PROGRESS_MESSAGE = 4;
    protected static final int RETRY_MESSAGE = 5;
    protected static final int START_MESSAGE = 2;
    protected static final int SUCCESS_MESSAGE = 0;
    public static final String UTF8_BOM = "\ufeff";
    private WeakReference<Object> TAG;
    private Handler handler;
    private Looper looper;
    private Header[] requestHeaders;
    private URI requestURI;
    private String responseCharset;
    private boolean usePoolThread;
    private boolean useSynchronousMode;

    private static class ResponderHandler extends Handler {
        private final AsyncHttpResponseHandler mResponder;

        ResponderHandler(AsyncHttpResponseHandler r3, Looper r4) {
            super(r4);
            this.mResponder = r3;
        }

        @Override // android.os.Handler
        public void handleMessage(Message r3) {
            this.mResponder.handleMessage(r3);
        }
    }

    public AsyncHttpResponseHandler() {
        this(null);
    }

    public String getCharset() {
        String r3 = this.responseCharset;
        if (r3 != null) goto L6;
        return "UTF-8";
    L6:
        return r3;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public Header[] getRequestHeaders() {
        return this.requestHeaders;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public URI getRequestURI() {
        return this.requestURI;
    }

    byte[] getResponseData(HttpEntity r12) throws IOException {
        if (r12 == null) goto L33;
        InputStream r3 = r12.getContent();
        if (r3 == null) goto L43;
        long r4 = r12.getContentLength();
        if (r4 > 2147483647L) goto L32;
        long r5 = 0;
        if (r4 > 0) goto L10;
        int r7 = 4096;
    L37:
        ByteArrayBuffer r8 = new ByteArrayBuffer(r7);     // Catch: OutOfMemoryError -> L29
        byte[] r6 = new byte[4096];     // Catch: Throwable -> L23
    L13:
        int r9 = r3.read(r6);     // Catch: Throwable -> L23
        if (r9 == (-1)) goto L25;
        if (Thread.currentThread().isInterrupted() == true) goto L25;
        r5 = r5 + ((long) r9);     // Catch: Throwable -> L23
        r8.append(r6, 0, r9);     // Catch: Throwable -> L23
        if (r4 > 0) goto L20;
        long r10 = 1;
    L21:
        sendProgressMessage(r5, r10);     // Catch: Throwable -> L23
    L20:
        r10 = r4;
    L25:
        AsyncHttpClient.silentCloseInputStream(r3);     // Catch: OutOfMemoryError -> L29
        AsyncHttpClient.endEntityViaReflection(r12);     // Catch: OutOfMemoryError -> L29
        return r8.toByteArray();
    L23:
        th = move-exception;
        AsyncHttpClient.silentCloseInputStream(r3);     // Catch: OutOfMemoryError -> L29
        AsyncHttpClient.endEntityViaReflection(r12);     // Catch: OutOfMemoryError -> L29
        throw th;     // Catch: OutOfMemoryError -> L29
    L29:
        System.gc();
        throw new IOException("File too large to fit into available memory");
    L10:
        r7 = (int) r4;
        goto L37
    L32:
        throw new IllegalArgumentException("HTTP entity too large to be buffered in memory");
    L43:
        return null;
    L33:
        return null;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public Object getTag() {
        return this.TAG.get();
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public boolean getUsePoolThread() {
        return this.usePoolThread;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public boolean getUseSynchronousMode() {
        return this.useSynchronousMode;
    }

    protected void handleMessage(Message r8) {
    L7:
        th = move-exception;
        onUserException(th);
        return;
    L4:
        switch(r8.what) {
            case 0: goto L32;
            case 1: goto L26;
            case 2: goto L25;
            case 3: goto L24;
            case 4: goto L15;
            case 5: goto L9;
            case 6: goto L6;
            default: goto L43;
        };
    L6:
        onCancel();     // Catch: Throwable -> L7
        goto L43
    L9:
        Object[] r9 = (Object[]) r8.obj;     // Catch: Throwable -> L7
        if (r9 != null) goto L12;
    L14:
        AsyncHttpClient.log.e(LOG_TAG, "RETRY_MESSAGE didn't get enough params");     // Catch: Throwable -> L7
        goto L43
    L12:
        if (r9.length != 1) goto L14;
        onRetry(((Integer) r9[0]).intValue());     // Catch: Throwable -> L7
        goto L43
    L15:
        Object[] r10 = (Object[]) r8.obj;     // Catch: Throwable -> L7
        if (r10 != null) goto L18;
    L23:
        AsyncHttpClient.log.e(LOG_TAG, "PROGRESS_MESSAGE didn't got enough params");     // Catch: Throwable -> L7
        goto L43
    L18:
        if (r10.length < 2) goto L23;
        onProgress(((Long) r10[0]).longValue(), ((Long) r10[1]).longValue());     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        AsyncHttpClient.log.e(LOG_TAG, "custom onProgress contains an error", th);     // Catch: Throwable -> L7
        goto L43
    L24:
        onFinish();     // Catch: Throwable -> L7
        goto L43
    L25:
        onStart();     // Catch: Throwable -> L7
        goto L43
    L26:
        Object[] r11 = (Object[]) r8.obj;     // Catch: Throwable -> L7
        if (r11 != null) goto L29;
    L31:
        AsyncHttpClient.log.e(LOG_TAG, "FAILURE_MESSAGE didn't got enough params");     // Catch: Throwable -> L7
        goto L43
    L29:
        if (r11.length < 4) goto L31;
        onFailure(((Integer) r11[0]).intValue(), (Header[]) r11[1], (byte[]) r11[2], (Throwable) r11[3]);     // Catch: Throwable -> L7
        goto L43
    L32:
        Object[] r12 = (Object[]) r8.obj;     // Catch: Throwable -> L7
        if (r12 != null) goto L35;
    L37:
        AsyncHttpClient.log.e(LOG_TAG, "SUCCESS_MESSAGE didn't got enough params");     // Catch: Throwable -> L7
        goto L43
    L35:
        if (r12.length < 3) goto L37;
        onSuccess(((Integer) r12[0]).intValue(), (Header[]) r12[1], (byte[]) r12[2]);     // Catch: Throwable -> L7
    L43:
    }

    protected Message obtainMessage(int r3, Object r4) {
        return Message.obtain(this.handler, r3, r4);
    }

    public void onCancel() {
        AsyncHttpClient.log.d(LOG_TAG, "Request got cancelled");
    }

    public abstract void onFailure(int r3, Header[] r4, byte[] r5, Throwable r6);

    public void onFinish() {
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void onPostProcessResponse(ResponseHandlerInterface r3, HttpResponse r4) {
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void onPreProcessResponse(ResponseHandlerInterface r3, HttpResponse r4) {
    }

    public void onProgress(long r7, long r9) {
        LogInterface r3 = AsyncHttpClient.log;
        Locale r4 = Locale.US;
        Long r5 = Long.valueOf(r7);
        Long r6 = Long.valueOf(r9);
        if (r9 <= 0) goto L5;
        double r8 = ((r7 * 1.0d) / r9) * 100.0d;
    L6:
        r3.v(LOG_TAG, String.format(r4, "Progress %d from %d (%2.0f%%)", new Object[]{r5, r6, Double.valueOf(r8)}));
        return;
    L5:
        r8 = -1.0d;
        goto L6
    }

    public void onRetry(int r4) {
        AsyncHttpClient.log.d(LOG_TAG, String.format(Locale.US, "Request retry no. %d", new Object[]{Integer.valueOf(r4)}));
    }

    public void onStart() {
    }

    public abstract void onSuccess(int r3, Header[] r4, byte[] r5);

    public void onUserException(Throwable r4) {
        AsyncHttpClient.log.e(LOG_TAG, "User-space exception detected!", r4);
        throw new RuntimeException(r4);
    }

    protected void postRunnable(Runnable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (getUseSynchronousMode() == true) goto L10;
        Handler r4 = this.handler;
        if (r4 == null) goto L10;
        r4.post(r3);
        return;
    L10:
        r3.run();
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendCancelMessage() {
        sendMessage(obtainMessage(6, null));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendFailureMessage(int r3, Header[] r4, byte[] r5, Throwable r6) {
        sendMessage(obtainMessage(1, new Object[]{Integer.valueOf(r3), r4, r5, r6}));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendFinishMessage() {
        sendMessage(obtainMessage(3, null));
    }

    protected void sendMessage(Message r3) {
        if (getUseSynchronousMode() == false) goto L5;
    L15:
        handleMessage(r3);
        return;
    L5:
        if (this.handler == null) goto L15;
        if (Thread.currentThread().isInterrupted() == false) goto L10;
        return;
    L10:
        if (this.handler == null) goto L12;
        boolean r4 = true;
    L13:
        Utils.asserts(r4, "handler should not be null!");
        this.handler.sendMessage(r3);
        return;
    L12:
        r4 = false;
        goto L13
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendProgressMessage(long r3, long r4) {
        sendMessage(obtainMessage(4, new Object[]{Long.valueOf(r3), Long.valueOf(r4)}));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void sendResponseMessage(HttpResponse r6) throws IOException {
        if (Thread.currentThread().isInterrupted() == true) goto L12;
        StatusLine r3 = r6.getStatusLine();
        byte[] r4 = getResponseData(r6.getEntity());
        if (Thread.currentThread().isInterrupted() == false) goto L7;
        return;
    L7:
        if (r3.getStatusCode() < 300) goto L10;
        sendFailureMessage(r3.getStatusCode(), r6.getAllHeaders(), r4, new HttpResponseException(r3.getStatusCode(), r3.getReasonPhrase()));
        return;
    L10:
        sendSuccessMessage(r3.getStatusCode(), r6.getAllHeaders(), r4);
        return;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendRetryMessage(int r3) {
        sendMessage(obtainMessage(5, new Object[]{Integer.valueOf(r3)}));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendStartMessage() {
        sendMessage(obtainMessage(2, null));
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public final void sendSuccessMessage(int r3, Header[] r4, byte[] r5) {
        sendMessage(obtainMessage(0, new Object[]{Integer.valueOf(r3), r4, r5}));
    }

    public void setCharset(String r3) {
        this.responseCharset = r3;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setRequestHeaders(Header[] r3) {
        this.requestHeaders = r3;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setRequestURI(URI r3) {
        this.requestURI = r3;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setTag(Object r3) {
        this.TAG = new WeakReference(r3);
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setUsePoolThread(boolean r3) {
        if (r3 == false) goto L4;
        this.looper = null;
        this.handler = null;
    L4:
        this.usePoolThread = r3;
    }

    @Override // com.loopj.android.http.ResponseHandlerInterface
    public void setUseSynchronousMode(boolean r3) {
        if (r3 == false) goto L4;
    L6:
        if (r3 == false) goto L8;
    L10:
        if (r3 == true) goto L12;
    L14:
        this.useSynchronousMode = r3;
        return;
    L12:
        if (this.handler == null) goto L14;
        this.handler = null;
        goto L14
    L8:
        if (this.handler != null) goto L10;
        this.handler = new ResponderHandler(this, this.looper);
        goto L14
    L4:
        if (this.looper != null) goto L6;
        AsyncHttpClient.log.w(LOG_TAG, "Current thread has not called Looper.prepare(). Forcing synchronous mode.");
        r3 = true;
        goto L6
    }

    public AsyncHttpResponseHandler(Looper r3) {
        if (r3 != null) goto L4;
        r3 = Looper.myLooper();
    L4:
        this(r3, false);
    }

    public AsyncHttpResponseHandler(boolean r3) {
        if (r3 == false) goto L4;
        Looper r4 = null;
    L5:
        this(r4, r3);
        return;
    L4:
        r4 = Looper.myLooper();
        goto L5
    }

    private AsyncHttpResponseHandler(Looper r4, boolean r5) {
        this.responseCharset = "UTF-8";
        this.requestURI = null;
        this.requestHeaders = null;
        this.looper = null;
        this.TAG = new WeakReference(null);
        boolean r3 = false;
        if (r5 == true) goto L7;
        if (r4 == null) goto L6;
        r3 = true;
    L6:
        Utils.asserts(r3, "use looper thread, must call Looper.prepare() first!");
        this.looper = r4;
        this.handler = new ResponderHandler(this, r4);
    L10:
        this.usePoolThread = r5;
        return;
    L7:
        if (r4 != null) goto L9;
        r3 = true;
    L9:
        Utils.asserts(r3, "use pool thread, looper should be null!");
        this.looper = null;
        this.handler = null;
        goto L10
    }
}
