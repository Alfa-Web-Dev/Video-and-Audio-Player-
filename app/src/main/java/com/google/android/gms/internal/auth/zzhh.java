package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzhh extends zzhi {
    zzhh(Unsafe r3) {
        super(r3);
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final double zza(Object r3, long r4) {
        return Double.longBitsToDouble(this.zza.getLong(r3, r4));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final float zzb(Object r3, long r4) {
        return Float.intBitsToFloat(this.zza.getInt(r3, r4));
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zzc(Object r3, long r4, boolean r5) {
        if (zzhj.zza == false) goto L6;
        zzhj.zzi(r3, r4, r5);
        return;
    L6:
        zzhj.zzj(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zzd(Object r7, long r8, double r10) {
        long r4 = Double.doubleToLongBits(r10);
        this.zza.putLong(r7, r8, r4);
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final void zze(Object r3, long r4, float r5) {
        int r6 = Float.floatToIntBits(r5);
        this.zza.putInt(r3, r4, r6);
    }

    @Override // com.google.android.gms.internal.auth.zzhi
    public final boolean zzf(Object r3, long r4) {
        if (zzhj.zza == false) goto L7;
        return zzhj.zzq(r3, r4);
    L7:
        return zzhj.zzr(r3, r4);
    }
}
