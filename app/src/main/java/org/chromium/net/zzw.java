package org.chromium.net;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f98690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzx f98691b;

    zzw(zzx r3, int r4) {
        this.f98690a = r4;
        Objects.requireNonNull(r3);
        this.f98691b = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkChangeNotifierAutoDetect.m451$$Nest$fgetmObserver(this.f98691b.f98693b).onConnectionTypeChanged(this.f98690a);
    }
}
