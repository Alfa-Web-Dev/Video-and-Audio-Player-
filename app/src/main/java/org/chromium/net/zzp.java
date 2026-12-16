package org.chromium.net;

import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzp implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NetworkChangeNotifierAutoDetect f98674a;

    zzp(NetworkChangeNotifierAutoDetect r3) {
        Objects.requireNonNull(r3);
        this.f98674a = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NetworkChangeNotifierAutoDetect r3 = this.f98674a;
        if (NetworkChangeNotifierAutoDetect.m450$$Nest$fgetmIgnoreNextBroadcast(r3) == false) goto L6;
        NetworkChangeNotifierAutoDetect.m453$$Nest$fputmIgnoreNextBroadcast(r3, false);
        return;
    L6:
        NetworkChangeNotifierAutoDetect.m454$$Nest$mconnectionTypeChanged(r3);
    }
}
