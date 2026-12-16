package com.google.android.gms.auth.api.accounttransfer;

import android.os.RemoteException;
import com.google.android.gms.internal.auth.zzau;
import com.google.android.gms.internal.auth.zzax;

/* JADX INFO: loaded from: classes3.dex */
final class zze extends zzl {
    final /* synthetic */ zzax zza;

    zze(AccountTransferClient r3, int r4, zzax r5) {
        this.zza = r5;
        super(1607, null);
    }

    @Override // com.google.android.gms.auth.api.accounttransfer.zzl
    protected final void zza(zzau r3) throws RemoteException {
        r3.zzg(new zzd(this, this), this.zza);
    }
}
