package com.google.android.gms.internal.cast;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
final class zzeg extends zzei {
    private final Handler zza;

    public zzeg(Looper r3) {
        this.zza = new Handler(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzei
    public final void zza(zzef r4) {
        this.zza.postDelayed(r4.zzc(), 0);
    }
}
