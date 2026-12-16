package com.google.android.gms.internal.consent_sdk;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class zzsu extends zzsv {
    zzsu(Unsafe r3) {
        super(r3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final double zza(Object r3, long r4) {
        return Double.longBitsToDouble(this.zza.getLong(r3, r4));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final float zzb(Object r3, long r4) {
        return Float.intBitsToFloat(this.zza.getInt(r3, r4));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void zzc(Object r3, long r4, boolean r5) {
        if (zzsw.zzb == false) goto L6;
        zzsw.zzi(r3, r4, r5);
        return;
    L6:
        zzsw.zzj(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void zzd(Object r3, long r4, byte r5) {
        if (zzsw.zzb == false) goto L6;
        zzsw.zzk(r3, r4, r5);
        return;
    L6:
        zzsw.zzl(r3, r4, r5);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void zze(Object r7, long r8, double r10) {
        long r4 = Double.doubleToLongBits(r10);
        this.zza.putLong(r7, r8, r4);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final void zzf(Object r3, long r4, float r5) {
        int r6 = Float.floatToIntBits(r5);
        this.zza.putInt(r3, r4, r6);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsv
    public final boolean zzg(Object r3, long r4) {
        if (zzsw.zzb == false) goto L7;
        return zzsw.zzt(r3, r4);
    L7:
        return zzsw.zzu(r3, r4);
    }
}
