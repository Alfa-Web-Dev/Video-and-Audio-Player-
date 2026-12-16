package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
final class zznc implements zznk {
    private final zznk[] zza;

    zznc(zznk... r3) {
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.measurement.zznk
    public final boolean zzb(Class r4) {
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L10;
        if (this.zza[r3].zzb(r4) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.zznk
    public final zznj zzc(Class r4) {
        int r3 = 0;
    L4:
        if (r3 >= 2) goto L11;
        zznk r5 = this.zza[r3];
        if (r5.zzb(r4) == true) goto L8;
        r3 = r3 + 1;
        goto L4
    L8:
        return r5.zzc(r4);
    L11:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r4.getName()));
    }
}
