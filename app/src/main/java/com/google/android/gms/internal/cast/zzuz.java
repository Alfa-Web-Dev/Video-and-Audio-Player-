package com.google.android.gms.internal.cast;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzuz extends zzva {
    zzuz(Unsafe r3) {
        super(r3);
    }

    @Override // com.google.android.gms.internal.cast.zzva
    public final double zza(Object r3, long r4) {
        return Double.longBitsToDouble(this.zza.getLong(r3, r4));
    }

    @Override // com.google.android.gms.internal.cast.zzva
    public final float zzb(Object r3, long r4) {
        return Float.intBitsToFloat(this.zza.getInt(r3, r4));
    }

    @Override // com.google.android.gms.internal.cast.zzva
    public final void zzc(Object r3, long r4, boolean r5) {
        if (zzvb.zzb == false) goto L6;
        zzvb.zzi(r3, r4, r5);
        return;
    L6:
        zzvb.zzj(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzva
    public final void zzd(Object r3, long r4, byte r5) {
        if (zzvb.zzb == false) goto L6;
        zzvb.zzk(r3, r4, r5);
        return;
    L6:
        zzvb.zzl(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.cast.zzva
    public final void zze(Object r7, long r8, double r10) {
        long r4 = Double.doubleToLongBits(r10);
        this.zza.putLong(r7, r8, r4);
    }

    @Override // com.google.android.gms.internal.cast.zzva
    public final void zzf(Object r3, long r4, float r5) {
        int r6 = Float.floatToIntBits(r5);
        this.zza.putInt(r3, r4, r6);
    }

    @Override // com.google.android.gms.internal.cast.zzva
    public final boolean zzg(Object r3, long r4) {
        if (zzvb.zzb == false) goto L7;
        return zzvb.zzt(r3, r4);
    L7:
        return zzvb.zzu(r3, r4);
    }
}
