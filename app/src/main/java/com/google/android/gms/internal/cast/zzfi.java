package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zzfi {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    zzfi(Object r3, Object r4, Object r5) {
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
    }

    final IllegalArgumentException zza() {
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(this.zza) + "=" + String.valueOf(this.zzb) + " and " + String.valueOf(this.zza) + "=" + String.valueOf(this.zzc));
    }
}
