package com.google.android.gms.tasks;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zza implements OnSuccessListener {
    final /* synthetic */ OnTokenCanceledListener zza;

    zza(zzb r3, OnTokenCanceledListener r4) {
        this.zza = r4;
        Objects.requireNonNull(r3);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* bridge */ /* synthetic */ void onSuccess(Object r3) {
        Void r4 = (Void) r3;
        this.zza.onCanceled();
    }
}
