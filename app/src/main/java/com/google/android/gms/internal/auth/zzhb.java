package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
final class zzhb extends zzgz {
    zzhb() {
    }

    @Override // com.google.android.gms.internal.auth.zzgz
    final /* bridge */ /* synthetic */ Object zza(Object r3) {
        zzev r4 = (zzev) r3;
        zzha r5 = r4.zzc;
        if (r5 != zzha.zza()) goto L6;
        zzha r6 = zzha.zzd();
        r4.zzc = r6;
        return r6;
    L6:
        return r5;
    }

    @Override // com.google.android.gms.internal.auth.zzgz
    final /* synthetic */ Object zzb(Object r3) {
        return ((zzev) r3).zzc;
    }

    @Override // com.google.android.gms.internal.auth.zzgz
    final /* bridge */ /* synthetic */ Object zzc(Object r3, Object r4) {
        if (zzha.zza().equals(r4) == false) goto L5;
    L9:
        return r3;
    L5:
        if (zzha.zza().equals(r3) == false) goto L8;
        zzha r5 = (zzha) r3;
        return zzha.zzc(r5, (zzha) r4);
    L8:
        zzha r6 = (zzha) r3;
        r6.zzb((zzha) r4);
        goto L9
    }

    @Override // com.google.android.gms.internal.auth.zzgz
    final /* bridge */ /* synthetic */ void zzd(Object r3, int r4, long r5) {
        zzha r6 = (zzha) r3;
        r6.zzh(r4 << 3, Long.valueOf(r5));
    }

    @Override // com.google.android.gms.internal.auth.zzgz
    final void zze(Object r3) {
        ((zzev) r3).zzc.zzf();
    }

    @Override // com.google.android.gms.internal.auth.zzgz
    final /* synthetic */ void zzf(Object r3, Object r4) {
        zzha r5 = (zzha) r4;
        ((zzev) r3).zzc = r5;
    }
}
