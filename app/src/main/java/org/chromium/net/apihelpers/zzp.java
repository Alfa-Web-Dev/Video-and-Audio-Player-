package org.chromium.net.apihelpers;

import java.util.concurrent.CompletableFuture;
import org.chromium.net.CronetException;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
final class zzp implements CronetRequestCompletionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ CompletableFuture f97715a;

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public final void a(UrlResponseInfo r3, Object r4) {
        CronetResponse r5 = new CronetResponse(r3, r4);
        this.f97715a.complete(r5);
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public final void b(UrlResponseInfo r3) {
        zzo r4 = new zzo(this, "The request was canceled!", null);
        this.f97715a.completeExceptionally(r4);
    }

    @Override // org.chromium.net.apihelpers.CronetRequestCompletionListener
    public final void c(UrlResponseInfo r3, CronetException r4) {
        this.f97715a.completeExceptionally(r4);
    }
}
