package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.net.CronetException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class zzez extends UrlRequest.Callback {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final UrlRequest.Callback f98286k;

    public zzez(UrlRequest.Callback r3) {
        this.f98286k = r3;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onCanceled(UrlRequest r3, UrlResponseInfo r4) {
        this.f98286k.onCanceled(r3, r4);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onFailed(UrlRequest r3, UrlResponseInfo r4, CronetException r5) {
        this.f98286k.onFailed(r3, r4, r5);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onReadCompleted(UrlRequest r3, UrlResponseInfo r4, ByteBuffer r5) {
        this.f98286k.onReadCompleted(r3, r4, r5);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onRedirectReceived(UrlRequest r3, UrlResponseInfo r4, String r5) {
        this.f98286k.onRedirectReceived(r3, r4, r5);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onResponseStarted(UrlRequest r3, UrlResponseInfo r4) {
        this.f98286k.onResponseStarted(r3, r4);
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final void onSucceeded(UrlRequest r3, UrlResponseInfo r4) {
        this.f98286k.onSucceeded(r3, r4);
    }
}
