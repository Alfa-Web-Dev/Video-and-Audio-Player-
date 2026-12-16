package org.chromium.net.impl;

import org.chromium.net.UrlRequest;

/* JADX INFO: loaded from: classes7.dex */
public final class VersionSafeCallbacks$UrlRequestStatusListener extends UrlRequest.StatusListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final UrlRequest.StatusListener f97961a;

    public VersionSafeCallbacks$UrlRequestStatusListener(UrlRequest.StatusListener r3) {
        this.f97961a = r3;
    }

    @Override // org.chromium.net.UrlRequest.StatusListener
    public final void onStatus(int r3) {
        this.f97961a.onStatus(r3);
    }
}
