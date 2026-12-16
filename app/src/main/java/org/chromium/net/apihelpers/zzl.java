package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
final class zzl extends ByteArrayCronetCallback {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ RedirectHandler f97712n;

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    protected final boolean f(UrlResponseInfo r3, String r4) {
        return this.f97712n.a(r3, r4);
    }
}
