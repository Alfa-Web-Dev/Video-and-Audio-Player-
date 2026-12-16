package cz.msebera.android.httpclient.impl.execchain;

import cz.msebera.android.httpclient.Header;
import cz.msebera.android.httpclient.HttpEntity;
import cz.msebera.android.httpclient.HttpEntityEnclosingRequest;
import cz.msebera.android.httpclient.HttpRequest;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes6.dex */
class RequestEntityProxy implements HttpEntity {
    private boolean consumed;
    private final HttpEntity original;

    RequestEntityProxy(HttpEntity r3) {
        this.consumed = false;
        this.original = r3;
    }

    static void enhance(HttpEntityEnclosingRequest r3) {
        HttpEntity r4 = r3.getEntity();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isRepeatable() == false) goto L7;
        return;
    L7:
        if (isEnhanced(r4) == true) goto L12;
        r3.setEntity(new RequestEntityProxy(r4));
        return;
    }

    static boolean isEnhanced(HttpEntity r3) {
        return r3 instanceof RequestEntityProxy;
    }

    static boolean isRepeatable(HttpRequest r3) {
        if ((r3 instanceof HttpEntityEnclosingRequest) == false) goto L13;
        HttpEntity r4 = ((HttpEntityEnclosingRequest) r3).getEntity();
        if (r4 == null) goto L13;
        if (isEnhanced(r4) == false) goto L12;
        if (((RequestEntityProxy) r4).isConsumed() == true) goto L12;
        return true;
    L12:
        return r4.isRepeatable();
    L13:
        return true;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public void consumeContent() throws IOException {
        this.consumed = true;
        this.original.consumeContent();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public InputStream getContent() throws IOException, IllegalStateException {
        return this.original.getContent();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public Header getContentEncoding() {
        return this.original.getContentEncoding();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public long getContentLength() {
        return this.original.getContentLength();
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public Header getContentType() {
        return this.original.getContentType();
    }

    public HttpEntity getOriginal() {
        return this.original;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isChunked() {
        return this.original.isChunked();
    }

    public boolean isConsumed() {
        return this.consumed;
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isStreaming() {
        return this.original.isStreaming();
    }

    public String toString() {
        return "RequestEntityProxy{" + this.original + '}';
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public void writeTo(OutputStream r3) throws IOException {
        this.consumed = true;
        this.original.writeTo(r3);
    }

    @Override // cz.msebera.android.httpclient.HttpEntity
    public boolean isRepeatable() {
        return this.original.isRepeatable();
    }
}
