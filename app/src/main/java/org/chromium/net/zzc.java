package org.chromium.net;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"NewApi"})
final class zzc implements android.net.http.Proxy.HttpConnectCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Proxy.HttpConnectCallback f98656a;

    zzc(Proxy.HttpConnectCallback r3) {
        if (AndroidProxyOptions.areProxyApisEnabled() == false) goto L7;
        this.f98656a = r3;
        return;
    L7:
        throw new AssertionError("AndroidProxy requires the proxy APIs to be enabled");
    }
}
