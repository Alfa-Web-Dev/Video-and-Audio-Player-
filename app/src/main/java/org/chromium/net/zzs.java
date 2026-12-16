package org.chromium.net;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzs implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f98679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f98680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f98681c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzx f98682d;

    zzs(zzx r3, long r4, int r5, boolean r6) {
        this.f98679a = r4;
        this.f98680b = r5;
        this.f98681c = r6;
        Objects.requireNonNull(r3);
        this.f98682d = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkChangeNotifierAutoDetect r3 = this.f98682d.f98693b;
        NetworkChangeNotifierAutoDetect.Observer r4 = NetworkChangeNotifierAutoDetect.m451$$Nest$fgetmObserver(r3);
        long r5 = this.f98679a;
        int r6 = this.f98680b;
        r4.onNetworkConnect(r5, r6);
        if (this.f98681c == false) goto L6;
        NetworkChangeNotifierAutoDetect.m451$$Nest$fgetmObserver(r3).onConnectionTypeChanged(r6);
        NetworkChangeNotifierAutoDetect.m451$$Nest$fgetmObserver(r3).purgeActiveNetworkList(new long[]{r5});
        return;
    }
}
