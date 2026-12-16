package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzaz implements Comparator {
    final /* synthetic */ zzai zza;
    final /* synthetic */ zzg zzb;

    zzaz(zzai r3, zzg r4) {
        this.zza = r3;
        this.zzb = r4;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r6, Object r7) {
        zzao r8 = (zzao) r6;
        zzao r9 = (zzao) r7;
        if ((r8 instanceof zzat) == false) goto L9;
        if ((r9 instanceof zzat) == true) goto L7;
        return 1;
    L7:
        return 0;
    L9:
        if ((r9 instanceof zzat) == false) goto L12;
        return -1;
    L12:
        zzai r3 = this.zza;
        if (r3 != null) goto L17;
        return r8.zzc().compareTo(r9.zzc());
    L17:
        return (int) zzh.zzi(r3.zza(this.zzb, Arrays.asList(new zzao[]{r8, r9})).zzd().doubleValue());
    }
}
