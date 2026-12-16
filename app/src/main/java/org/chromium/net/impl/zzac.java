package org.chromium.net.impl;

import ads_mobile_sdk.dh4;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
class zzac extends BidirectionalStream.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzae f97968a;

    /* synthetic */ zzac(zzae r3, zzad r4) {
        Objects.requireNonNull(r3);
        this.f97968a = r3;
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onCanceled(BidirectionalStream r4, UrlResponseInfo r5) {
        zzae r3 = this.f97968a;
        zzae.o(r3, r4);
        if (r4 != r3.f97970b) goto L5;
        zzae.l(r3).f(CronetLogger.CronetAdaptiveTrafficRequestState.f97776f);
    L7:
        if (zzae.h(r3).get() != r4) goto L9;
    L12:
        zzae.i(r3).onCanceled(r3, r5);
        zzae.m(r3).c(zzae.l(r3));
        zzae.k(r3).i(r3);
        return;
    L9:
        if (zzae.g(r3).getAndSet(true) == true) goto L12;
        return;
    L5:
        zzae.l(r3).e(CronetLogger.CronetAdaptiveTrafficRequestState.f97776f);
        goto L7
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onFailed(BidirectionalStream r4, UrlResponseInfo r5, CronetException r6) {
        zzae r3 = this.f97968a;
        zzae.o(r3, r4);
        if (r4 != r3.f97970b) goto L5;
        zzae.l(r3).f(CronetLogger.CronetAdaptiveTrafficRequestState.f97775e);
    L7:
        if (zzae.h(r3).get() != r4) goto L9;
    L12:
        zzae.i(r3).onFailed(r3, r5, r6);
        zzae.m(r3).c(zzae.l(r3));
        zzae.k(r3).i(r3);
        return;
    L9:
        if (zzae.g(r3).getAndSet(true) == true) goto L12;
        return;
    L5:
        zzae.l(r3).e(CronetLogger.CronetAdaptiveTrafficRequestState.f97775e);
        goto L7
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onReadCompleted(BidirectionalStream r3, UrlResponseInfo r4, ByteBuffer r5, boolean r6) {
        zzae r7 = this.f97968a;
        zzae.o(r7, r3);
        if (zzae.h(r7).get() != r3) goto L6;
        zzae.i(r7).onReadCompleted(r7, r4, r5, r6);
        return;
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public void onResponseHeadersReceived(BidirectionalStream r3, UrlResponseInfo r4) {
        zzae r5 = this.f97968a;
        zzae.o(r5, r3);
        if (zzae.h(r5).get() != r3) goto L6;
        zzae.i(r5).onResponseHeadersReceived(r5, r4);
        return;
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onResponseTrailersReceived(BidirectionalStream r3, UrlResponseInfo r4, UrlResponseInfo.HeaderBlock r5) {
        zzae r6 = this.f97968a;
        zzae.o(r6, r3);
        if (zzae.h(r6).get() != r3) goto L6;
        zzae.i(r6).onResponseTrailersReceived(r6, r4, r5);
        return;
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public void onStreamReady(BidirectionalStream r4) {
        zzae r3 = this.f97968a;
        zzae.o(r3, r4);
        AtomicReference r5 = zzae.h(r3);
    L4:
        if (dh4.a(r5, null, r4) == true) goto L5;
        if (r5.get() == null) goto L4;
        return;
    L5:
        zzae.p(r3, r4);
        zzae.i(r3).onStreamReady(r3);
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public final void onSucceeded(BidirectionalStream r4, UrlResponseInfo r5) {
        zzae r3 = this.f97968a;
        zzae.o(r3, r4);
        if (r4 != r3.f97970b) goto L5;
        zzae.l(r3).f(CronetLogger.CronetAdaptiveTrafficRequestState.f97774d);
    L7:
        if (zzae.h(r3).get() != r4) goto L10;
        zzae.i(r3).onSucceeded(r3, r5);
        zzae.m(r3).c(zzae.l(r3));
        zzae.k(r3).i(r3);
        return;
    L10:
        return;
    L5:
        zzae.l(r3).e(CronetLogger.CronetAdaptiveTrafficRequestState.f97774d);
        goto L7
    }

    @Override // org.chromium.net.BidirectionalStream.Callback
    public void onWriteCompleted(BidirectionalStream r3, UrlResponseInfo r4, ByteBuffer r5, boolean r6) {
        zzae r7 = this.f97968a;
        zzae.o(r7, r3);
        if (zzae.h(r7).get() != r3) goto L6;
        zzae.i(r7).onWriteCompleted(r7, r4, r5, r6);
        return;
    }
}
