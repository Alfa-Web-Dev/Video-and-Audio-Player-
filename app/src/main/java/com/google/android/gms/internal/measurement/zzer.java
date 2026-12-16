package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
final class zzer extends zzcz {
    private final com.google.android.gms.measurement.internal.zzjp zza;

    zzer(com.google.android.gms.measurement.internal.zzjp r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zzda
    public final void zze(String r7, String r8, Bundle r9, long r10) {
        this.zza.interceptEvent(r7, r8, r9, r10);
    }

    @Override // com.google.android.gms.internal.measurement.zzda
    public final int zzf() {
        return System.identityHashCode(this.zza);
    }
}
