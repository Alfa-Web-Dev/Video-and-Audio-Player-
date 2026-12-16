package org.chromium.net;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzr extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ NetworkChangeNotifierAutoDetect f98678a;

    /* synthetic */ zzr(NetworkChangeNotifierAutoDetect r3, NetworkChangeNotifierAutoDetectIA r4) {
        Objects.requireNonNull(r3);
        this.f98678a = r3;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network r3) {
        NetworkChangeNotifierAutoDetect r4 = this.f98678a;
        if (NetworkChangeNotifierAutoDetect.m452$$Nest$fgetmRegistered(r4) == false) goto L6;
        NetworkChangeNotifierAutoDetect.m454$$Nest$mconnectionTypeChanged(r4);
        return;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network r3, LinkProperties r4) {
        onAvailable(null);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r3) {
        onAvailable(null);
    }
}
