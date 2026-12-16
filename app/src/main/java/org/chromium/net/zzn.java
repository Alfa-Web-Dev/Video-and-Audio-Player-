package org.chromium.net;

import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes7.dex */
final class zzn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NetworkCapabilities f98672a;

    zzn(NetworkCapabilities r3) {
        this.f98672a = r3;
    }

    public final int a() {
        NetworkCapabilities r3 = this.f98672a;
        if (r3 == null) goto L7;
        return r3.getLinkDownstreamBandwidthKbps();
    L7:
        throw new UnsupportedOperationException("getLinkDownstreamBandwidthKbps is unavailable without wrapped NetworkCapabilities");
    }

    public final boolean b(int r3) {
        NetworkCapabilities r4 = this.f98672a;
        if (r4 != null) goto L5;
        return true;
    L5:
        return r4.hasCapability(r3);
    }

    public final boolean c(int r3) {
        NetworkCapabilities r4 = this.f98672a;
        if (r4 != null) goto L5;
        return true;
    L5:
        return r4.hasTransport(r3);
    }
}
