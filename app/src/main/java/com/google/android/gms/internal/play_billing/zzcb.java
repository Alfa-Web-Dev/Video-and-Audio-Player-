package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzcb {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    zzcb(Object r3, Object r4, Object r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    final IllegalArgumentException zza() {
        Object r3 = this.zzc;
        Object r4 = this.zzb;
        Object r5 = this.zza;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(r5) + "=" + String.valueOf(r4) + " and " + String.valueOf(r5) + "=" + String.valueOf(r3));
    }
}
