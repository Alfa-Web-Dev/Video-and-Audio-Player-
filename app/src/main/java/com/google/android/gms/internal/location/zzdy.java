package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* JADX INFO: loaded from: classes3.dex */
final class zzdy extends com.google.android.gms.location.zzy {
    private final zzdr zza;

    zzdy(zzdr r3) {
        this.zza = r3;
    }

    final zzdy zzc(ListenerHolder r3) {
        this.zza.zzb(r3);
        return this;
    }

    @Override // com.google.android.gms.location.zzz
    public final void zzd(Location r3) {
        this.zza.zza().notifyListener(new zzdw(this, r3));
    }

    @Override // com.google.android.gms.location.zzz
    public final void zze() {
        this.zza.zza().notifyListener(new zzdx(this));
    }

    final void zzf() {
        this.zza.zza().clear();
    }

    final /* synthetic */ zzdr zzg() {
        return this.zza;
    }
}
