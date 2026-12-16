package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzap implements zzao {
    private final String zza;
    private final ArrayList zzb;

    public zzap(String r3, List r4) {
        this.zza = r3;
        ArrayList r5 = new ArrayList();
        this.zzb = r5;
        r5.addAll(r4);
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzap) == true) goto L8;
        return false;
    L8:
        zzap r5 = (zzap) r4;
        String r3 = this.zza;
        if (r3 == null) goto L14;
        if (r3.equals(r5.zza) == true) goto L17;
    L15:
        return false;
    L17:
        return this.zzb.equals(r5.zzb);
    L14:
        if (r5.zza == null) goto L17;
        goto L15
    }

    public final int hashCode() {
        String r3 = this.zza;
        if (r3 == null) goto L5;
        int r4 = r3.hashCode();
    L7:
        return (r4 * 31) + this.zzb.hashCode();
    L5:
        r4 = 0;
        goto L7
    }

    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String r3, zzg r4, List r5) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return null;
    }

    public final ArrayList zzg() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        return this;
    }
}
