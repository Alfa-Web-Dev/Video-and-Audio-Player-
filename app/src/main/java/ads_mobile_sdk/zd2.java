package ads_mobile_sdk;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: loaded from: classes.dex */
public final class zd2 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ae2 f19829a;

    public zd2(ae2 r3) {
        this.f19829a = r3;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network r3, NetworkCapabilities r4) {
        ae2 r5 = this.f19829a;
        monitor-enter(r5);
        ae2 r6 = this.f19829a;     // Catch: Throwable -> L7
        r6.f365d = r3;     // Catch: Throwable -> L7
        r6.f364c = r4;     // Catch: Throwable -> L7
        monitor-exit(r5);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r3) {
        ae2 r4 = this.f19829a;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (r3.equals(this.f19829a.f365d) == false) goto L9;
        ae2 r5 = this.f19829a;     // Catch: Throwable -> L7
        r5.f365d = null;     // Catch: Throwable -> L7
        r5.f364c = null;     // Catch: Throwable -> L7
    L9:
        monitor-exit(r4);     // Catch: Throwable -> L7
    }
}
