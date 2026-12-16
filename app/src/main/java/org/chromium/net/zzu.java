package org.chromium.net;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzu implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f98686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzx f98687b;

    zzu(zzx r3, long r4) {
        this.f98686a = r4;
        Objects.requireNonNull(r3);
        this.f98687b = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkChangeNotifierAutoDetect.m451$$Nest$fgetmObserver(this.f98687b.f98693b).onNetworkSoonToDisconnect(this.f98686a);
    }
}
