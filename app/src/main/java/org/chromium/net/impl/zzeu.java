package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class zzeu extends BidirectionalStream.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BidirectionalStream.Callback f98281a;

    public zzeu(BidirectionalStream.Callback r3) {
        this.f98281a = r3;
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onCanceled(BidirectionalStream r3, UrlResponseInfo r4) {
        this.f98281a.onCanceled(r3, r4);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onFailed(BidirectionalStream r3, UrlResponseInfo r4, CronetException r5) {
        this.f98281a.onFailed(r3, r4, r5);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onReadCompleted(BidirectionalStream r3, UrlResponseInfo r4, ByteBuffer r5, boolean r6) {
        this.f98281a.onReadCompleted(r3, r4, r5, r6);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onResponseHeadersReceived(BidirectionalStream r3, UrlResponseInfo r4) {
        this.f98281a.onResponseHeadersReceived(r3, r4);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onResponseTrailersReceived(BidirectionalStream r3, UrlResponseInfo r4, UrlResponseInfo.HeaderBlock r5) {
        this.f98281a.onResponseTrailersReceived(r3, r4, r5);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onStreamReady(BidirectionalStream r3) {
        this.f98281a.onStreamReady(r3);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onSucceeded(BidirectionalStream r3, UrlResponseInfo r4) {
        this.f98281a.onSucceeded(r3, r4);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onWriteCompleted(BidirectionalStream r3, UrlResponseInfo r4, ByteBuffer r5, boolean r6) {
        this.f98281a.onWriteCompleted(r3, r4, r5, r6);
    }
}
