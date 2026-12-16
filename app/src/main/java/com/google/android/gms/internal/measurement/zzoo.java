package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzoo {
    final Unsafe zza;

    zzoo(Unsafe r3) {
        this.zza = r3;
    }

    public abstract void zza(Object r3, long r4, byte r5);

    public abstract boolean zzb(Object r3, long r4);

    public abstract void zzc(Object r3, long r4, boolean r5);

    public abstract float zzd(Object r3, long r4);

    public abstract void zze(Object r3, long r4, float r5);

    public abstract double zzf(Object r3, long r4);

    public abstract void zzg(Object r3, long r4, double r5);
}
