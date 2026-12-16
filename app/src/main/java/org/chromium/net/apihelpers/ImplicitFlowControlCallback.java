package org.chromium.net.apihelpers;

import java.nio.ByteBuffer;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public abstract class ImplicitFlowControlCallback extends UrlRequest.Callback {
    public ImplicitFlowControlCallback() {
    }

    protected abstract void a(UrlResponseInfo r3, ByteBuffer r4);

    protected abstract void b(UrlResponseInfo r3);

    protected abstract void c(UrlResponseInfo r3, CronetException r4);

    protected abstract void d(UrlResponseInfo r3);

    protected abstract void e(UrlResponseInfo r3);

    protected abstract boolean f(UrlResponseInfo r3, String r4);

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest r3, UrlResponseInfo r4) {
        b(r4);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest r3, UrlResponseInfo r4, CronetException r5) {
        c(r4, r5);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest r3, UrlResponseInfo r4, ByteBuffer r5) {
        ByteBuffer r6 = (ByteBuffer) r5.flip();
        a(r4, r5);
        ByteBuffer r7 = (ByteBuffer) r5.clear();
        r3.read(r5);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest r3, UrlResponseInfo r4, String r5) {
        if (f(r4, r5) == false) goto L6;
        r3.followRedirect();
        return;
    L6:
        r3.cancel();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest r3, UrlResponseInfo r4) {
        d(r4);
        r3.read(ByteBuffer.allocateDirect(32768));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest r3, UrlResponseInfo r4) {
        e(r4);
    }
}
