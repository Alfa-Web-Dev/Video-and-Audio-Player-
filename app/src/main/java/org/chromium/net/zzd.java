package org.chromium.net;

import android.annotation.SuppressLint;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"NewApi"})
final class zzd extends Proxy.HttpConnectCallback.Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final android.net.http.Proxy.HttpConnectCallback.Request f98657a;

    @Override // org.chromium.net.Proxy.HttpConnectCallback.Request, java.lang.AutoCloseable
    public final void close() {
        this.f98657a.close();
    }

    @Override // org.chromium.net.Proxy.HttpConnectCallback.Request
    public final void proceed(List r3) {
        this.f98657a.proceed(r3);
    }
}
