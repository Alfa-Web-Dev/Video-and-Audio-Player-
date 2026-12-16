package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzfj extends zzfl {
    /* synthetic */ zzfj(zzfi r3) {
        super(null);
    }

    @Override // com.google.android.gms.internal.auth.zzfl
    final void zza(Object r3, long r4) {
        ((zzez) zzhj.zzf(r3, r4)).zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzfl
    final void zzb(Object r5, Object r6, long r7) {
        zzez r3 = (zzez) zzhj.zzf(r5, r7);
        zzez r8 = (zzez) zzhj.zzf(r6, r7);
        int r4 = r3.size();
        int r9 = r8.size();
        if (r4 <= 0) goto L9;
        if (r9 <= 0) goto L9;
        if (r3.zzc() == true) goto L8;
        r3 = r3.zzd(r9 + r4);
    L8:
        r3.addAll(r8);
    L9:
        if (r4 <= 0) goto L12;
        r8 = r3;
    L12:
        zzhj.zzp(r5, r7, r8);
    }

    private zzfj() {
        super(null);
    }
}
