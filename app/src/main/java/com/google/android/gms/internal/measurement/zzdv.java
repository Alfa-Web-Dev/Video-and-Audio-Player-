package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzdv extends zzeq {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzfb zzb;

    zzdv(zzfb r3, Runnable r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
        this.zzb = r3;
        super(r3, true);
    }

    @Override // com.google.android.gms.internal.measurement.zzeq
    final void zza() throws RemoteException {
        ((zzcr) Preconditions.checkNotNull(this.zzb.zzQ())).retrieveAndUploadBatches(new zzdu(this, this.zza));
    }
}
