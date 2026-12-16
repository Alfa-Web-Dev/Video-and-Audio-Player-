package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzjy implements zzgs {
    static final zzgs zza = null;

    static {
        zza = new zzjy();
    }

    private zzjy() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzgs
    public final boolean zza(int r3) {
        if (r3 == 0) goto L19;
        if (r3 != 1) goto L6;
        zzjz r4 = zzjz.zzb;
    L20:
        if (r4 == null) goto L22;
        return true;
    L22:
        return false;
    L6:
        if (r3 != 2) goto L8;
        r4 = zzjz.zzc;
        goto L20
    L8:
        if (r3 != 3) goto L10;
        r4 = zzjz.zzd;
        goto L20
    L10:
        if (r3 != 4) goto L12;
        r4 = zzjz.zze;
        goto L20
    L12:
        if (r3 == 5) goto L14;
        r4 = null;
        goto L20
    L14:
        r4 = zzjz.zzf;
        goto L20
    L19:
        r4 = zzjz.zza;
        goto L20
    }
}
