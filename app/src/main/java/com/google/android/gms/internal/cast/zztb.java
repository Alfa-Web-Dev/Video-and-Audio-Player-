package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
final class zztb extends zztd {
    /* synthetic */ zztb(zzta r3) {
        super(null);
    }

    @Override // com.google.android.gms.internal.cast.zztd
    final void zza(Object r3, long r4) {
        ((zzsp) zzvb.zzf(r3, r4)).zzb();
    }

    @Override // com.google.android.gms.internal.cast.zztd
    final void zzb(Object r5, Object r6, long r7) {
        zzsp r3 = (zzsp) zzvb.zzf(r5, r7);
        zzsp r8 = (zzsp) zzvb.zzf(r6, r7);
        int r4 = r3.size();
        int r9 = r8.size();
        if (r4 <= 0) goto L9;
        if (r9 <= 0) goto L9;
        if (r3.zzc() == true) goto L8;
        r3 = r3.zzg(r9 + r4);
    L8:
        r3.addAll(r8);
    L9:
        if (r4 <= 0) goto L12;
        r8 = r3;
    L12:
        zzvb.zzs(r5, r7, r8);
    }

    private zztb() {
        super(null);
    }
}
