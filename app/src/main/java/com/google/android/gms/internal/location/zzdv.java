package com.google.android.gms.internal.location;

import android.os.RemoteException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* JADX INFO: loaded from: classes3.dex */
final class zzdv extends com.google.android.gms.location.zzv {
    private final zzdr zza;

    zzdv(zzdr r3) {
        this.zza = r3;
    }

    final zzdv zzc(ListenerHolder r3) {
        this.zza.zzb(r3);
        return this;
    }

    @Override // com.google.android.gms.location.zzw
    public final void zzd(LocationResult r3) throws RemoteException {
        this.zza.zza().notifyListener(new zzds(this, r3));
    }

    @Override // com.google.android.gms.location.zzw
    public final void zze(LocationAvailability r3) throws RemoteException {
        this.zza.zza().notifyListener(new zzdt(this, r3));
    }

    @Override // com.google.android.gms.location.zzw
    public final void zzf() {
        this.zza.zza().notifyListener(new zzdu(this));
    }

    final void zzg() {
        this.zza.zza().clear();
    }

    final /* synthetic */ zzdr zzh() {
        return this.zza;
    }
}
