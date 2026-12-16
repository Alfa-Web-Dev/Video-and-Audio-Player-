package com.google.android.gms.internal.cast;

import com.google.android.gms.cast.Cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzce extends Cast.Listener {
    final /* synthetic */ zzcf zza;

    zzce(zzcf r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.cast.Cast.Listener
    public final void onVolumeChanged() {
        this.zza.zza();
    }
}
