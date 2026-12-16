package com.google.android.gms.cast.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzal implements zzat {
    final /* synthetic */ zzat zza;
    final /* synthetic */ zzaq zzb;

    zzal(zzaq r3, zzat r4) {
        this.zzb = r3;
        this.zza = r4;
    }

    @Override // com.google.android.gms.cast.internal.zzat
    public final void zza(long r3, int r5, @Nullable Object r6) {
        zzaq.zzN(this.zzb, null);
        zzat r4 = this.zza;
        if (r4 == null) goto L6;
        r4.zza(r3, r5, r6);
        return;
    }

    @Override // com.google.android.gms.cast.internal.zzat
    public final void zzb(long r3) {
        zzat r4 = this.zza;
        if (r4 == null) goto L6;
        r4.zzb(r3);
        return;
    }
}
