package com.google.android.gms.internal.cast;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzut extends zzur {
    zzut() {
    }

    @Override // com.google.android.gms.internal.cast.zzur
    final /* synthetic */ int zza(Object r3) {
        return ((zzus) r3).zza();
    }

    @Override // com.google.android.gms.internal.cast.zzur
    final /* synthetic */ int zzb(Object r3) {
        return ((zzus) r3).zzb();
    }

    @Override // com.google.android.gms.internal.cast.zzur
    final /* synthetic */ Object zzc(Object r3) {
        return ((zzsh) r3).zzc;
    }

    @Override // com.google.android.gms.internal.cast.zzur
    final /* bridge */ /* synthetic */ Object zzd(Object r3, Object r4) {
        if (zzus.zzc().equals(r4) == false) goto L5;
    L9:
        return r3;
    L5:
        if (zzus.zzc().equals(r3) == false) goto L8;
        zzus r5 = (zzus) r3;
        return zzus.zze(r5, (zzus) r4);
    L8:
        zzus r6 = (zzus) r3;
        r6.zzd((zzus) r4);
        goto L9
    }

    @Override // com.google.android.gms.internal.cast.zzur
    final void zze(Object r3) {
        ((zzsh) r3).zzc.zzf();
    }

    @Override // com.google.android.gms.internal.cast.zzur
    final /* synthetic */ void zzf(Object r3, Object r4) {
        zzus r5 = (zzus) r4;
        ((zzsh) r3).zzc = r5;
    }

    @Override // com.google.android.gms.internal.cast.zzur
    final /* synthetic */ void zzg(Object r3, zzvi r4) throws IOException {
    }
}
