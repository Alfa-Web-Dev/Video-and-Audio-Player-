package org.chromium.net.impl;

import ads_mobile_sdk.dh4;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
final class zzab extends zzac {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzae f97967b;

    /* synthetic */ zzab(zzae r3, zzad r4) {
        Objects.requireNonNull(r3);
        this.f97967b = r3;
        super(r3, null);
    }

    @Override // org.chromium.net.impl.zzac, org.chromium.net.BidirectionalStream.Callback
    public final void onResponseHeadersReceived(BidirectionalStream r4, UrlResponseInfo r5) {
        zzae r3 = this.f97967b;
        zzae.o(r3, r4);
        AtomicReference r6 = zzae.h(r3);
    L4:
        if (dh4.a(r6, null, r4) == true) goto L5;
        if (r6.get() == null) goto L4;
    L15:
        super.onResponseHeadersReceived(r4, r5);
        return;
    L5:
        Object r7 = zzae.a(r3);
        monitor-enter(r7);
        zzae.d(r3).add(r4);     // Catch: Throwable -> L10
        monitor-exit(r7);     // Catch: Throwable -> L10
        zzae.p(this.f97967b, r4);
    L10:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.impl.zzac, org.chromium.net.BidirectionalStream.Callback
    public final void onStreamReady(BidirectionalStream r7) {
        zzae r3 = this.f97967b;
        zzae.o(r3, r7);
        Object r4 = zzae.a(r3);
        monitor-enter(r4);
        zzae.d(r3).add(r7);     // Catch: Throwable -> L8
        Iterator r5 = zzae.c(r3).iterator();     // Catch: Throwable -> L8
    L6:
        if (r5.hasNext() == false) goto L10;
        zzaa r6 = (zzaa) r5.next();     // Catch: Throwable -> L8
        ByteBuffer r8 = r6.f97965b.duplicate();     // Catch: Throwable -> L8
        zzae.b(r3).put(r8, r6);     // Catch: Throwable -> L8
        r7.write(r8, r6.f97966c);     // Catch: Throwable -> L8
        goto L6
    L10:
        monitor-exit(r4);     // Catch: Throwable -> L8
        r7.flush();
        zzae r9 = this.f97967b;
        if (zzae.f(r9).compareAndSet(false, true) == false) goto L20;
        zzae.i(r9).onStreamReady(r9);
        return;
    L20:
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // org.chromium.net.impl.zzac, org.chromium.net.BidirectionalStream.Callback
    public final void onWriteCompleted(BidirectionalStream r3, UrlResponseInfo r4, ByteBuffer r5, boolean r6) {
        zzae r7 = this.f97967b;
        zzae.o(r7, r3);
        Object r8 = zzae.a(r7);
        monitor-enter(r8);
        zzaa r9 = (zzaa) zzae.b(r7).remove(r5);     // Catch: Throwable -> L9
        if (r9 != null) goto L7;
    L13:
        monitor-exit(r8);     // Catch: Throwable -> L9
        ByteBuffer r10 = (ByteBuffer) r5.position(r5.limit());
        zzae.i(r7).onWriteCompleted(r7, r4, r5, r6);
        return;
    L7:
        if (zzae.e(r7).contains(r9) == true) goto L11;
        zzae.e(r7).add(r9);     // Catch: Throwable -> L9
        r5 = r9.f97964a;     // Catch: Throwable -> L9
        goto L13
    L11:
        monitor-exit(r8);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
