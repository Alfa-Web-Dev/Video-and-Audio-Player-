package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbb extends zzav {
    protected zzbb() {
        this.zza.add(zzbk.zzb);
        this.zza.add(zzbk.zzV);
        this.zza.add(zzbk.zzY);
    }

    @Override // com.google.android.gms.internal.measurement.zzav
    public final zzao zza(String r6, zzg r7, List r8) {
        zzbk r3 = zzbk.zza;
        int r4 = zzh.zze(r6).ordinal();
        if (r4 != 1) goto L5;
        zzh.zza(zzbk.zzb.name(), 2, r8);
        zzao r9 = r7.zza((zzao) r8.get(0));
        if (r9.zze().booleanValue() == true) goto L19;
        return r9;
    L19:
        return r7.zza((zzao) r8.get(1));
    L5:
        if (r4 != 47) goto L7;
        zzh.zza(zzbk.zzV.name(), 1, r8);
        return new zzaf(Boolean.valueOf(!r7.zza((zzao) r8.get(0)).zze().booleanValue()));
    L7:
        if (r4 != 50) goto L9;
        zzh.zza(zzbk.zzY.name(), 2, r8);
        zzao r10 = r7.zza((zzao) r8.get(0));
        if (r10.zze().booleanValue() == false) goto L13;
        return r10;
    L13:
        return r7.zza((zzao) r8.get(1));
    L9:
        return super.zzb(r6);
    }
}
