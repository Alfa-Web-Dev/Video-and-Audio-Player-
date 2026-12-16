package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzsv {
    final Unsafe zza;

    zzsv(Unsafe r3) {
        this.zza = r3;
    }

    public abstract double zza(Object r3, long r4);

    public abstract float zzb(Object r3, long r4);

    public abstract void zzc(Object r3, long r4, boolean r5);

    public abstract void zzd(Object r3, long r4, byte r5);

    public abstract void zze(Object r3, long r4, double r5);

    public abstract void zzf(Object r3, long r4, float r5);

    public abstract boolean zzg(Object r3, long r4);
}
