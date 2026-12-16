package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzon extends zzoo {
    zzon(Unsafe r3) {
        super(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final void zza(Object r3, long r4, byte r5) {
        if (zzop.zzb == false) goto L6;
        zzop.zzs(r3, r4, r5);
        return;
    L6:
        zzop.zzt(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final boolean zzb(Object r3, long r4) {
        if (zzop.zzb == false) goto L7;
        return zzop.zzu(r3, r4);
    L7:
        return zzop.zzv(r3, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final void zzc(Object r3, long r4, boolean r5) {
        if (zzop.zzb == false) goto L6;
        zzop.zzw(r3, r4, r5);
        return;
    L6:
        zzop.zzx(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final float zzd(Object r3, long r4) {
        return Float.intBitsToFloat(this.zza.getInt(r3, r4));
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final void zze(Object r3, long r4, float r5) {
        int r6 = Float.floatToIntBits(r5);
        this.zza.putInt(r3, r4, r6);
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final double zzf(Object r3, long r4) {
        return Double.longBitsToDouble(this.zza.getLong(r3, r4));
    }

    @Override // com.google.android.gms.internal.measurement.zzoo
    public final void zzg(Object r7, long r8, double r10) {
        long r4 = Double.doubleToLongBits(r10);
        this.zza.putLong(r7, r8, r4);
    }
}
