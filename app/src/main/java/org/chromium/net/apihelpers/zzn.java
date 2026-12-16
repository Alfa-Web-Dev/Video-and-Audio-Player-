package org.chromium.net.apihelpers;

import org.chromium.net.UrlResponseInfo;

/* JADX INFO: loaded from: classes7.dex */
final class zzn extends JsonCronetCallback {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ RedirectHandler f97714o;

    @Override // org.chromium.net.apihelpers.ImplicitFlowControlCallback
    protected final boolean f(UrlResponseInfo r3, String r4) {
        return this.f97714o.a(r3, r4);
    }
}
