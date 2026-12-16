package org.chromium.net;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzt implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f98683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f98684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzx f98685c;

    zzt(zzx r3, long r4, int r5) {
        this.f98683a = r4;
        this.f98684b = r5;
        Objects.requireNonNull(r3);
        this.f98685c = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkChangeNotifierAutoDetect.m451$$Nest$fgetmObserver(this.f98685c.f98693b).onNetworkConnect(this.f98683a, this.f98684b);
    }
}
