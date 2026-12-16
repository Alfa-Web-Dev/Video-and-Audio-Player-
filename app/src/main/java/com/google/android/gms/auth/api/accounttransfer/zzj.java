package com.google.android.gms.auth.api.accounttransfer;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.auth.zzan;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes3.dex */
class zzj extends zzan {
    final zzl zzb;

    public zzj(zzl r3) {
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.auth.zzan, com.google.android.gms.internal.auth.zzat
    public final void zzd(Status r3) {
        TaskCompletionSource r4 = this.zzb.zzb;
        int r5 = AccountTransferClient.zza;
        r4.setException(new AccountTransferException(r3));
    }
}
