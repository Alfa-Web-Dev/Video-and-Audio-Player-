package com.google.android.gms.internal.cast;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;

/* JADX INFO: loaded from: classes3.dex */
final class zzdb extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzdc zza;

    zzdb(zzdc r3) {
        this.zza = r3;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network r3) {
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLinkPropertiesChanged(Network r3, LinkProperties r4) {
        zzdc.zzc(this.zza, r3, r4);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network r3) {
        zzdc.zze(this.zza, r3);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onUnavailable() {
        zzdc.zzd(this.zza);
    }
}
