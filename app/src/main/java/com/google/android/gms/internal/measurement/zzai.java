package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzai implements zzao, zzak {
    protected final String zzd;
    protected final Map zze;

    public zzai(String r3) {
        this.zze = new HashMap();
        this.zzd = r3;
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzai) == true) goto L8;
        return false;
    L8:
        zzai r4 = (zzai) r3;
        String r5 = this.zzd;
        if (r5 != null) goto L11;
        return false;
    L11:
        return r5.equals(r4.zzd);
    }

    public final int hashCode() {
        String r3 = this.zzd;
        if (r3 != null) goto L5;
        return 0;
    L5:
        return r3.hashCode();
    }

    public abstract zzao zza(zzg r3, List r4);

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String r3, zzg r4, List r5) {
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(r3) == false) goto L7;
        return new zzas(this.zzd);
    L7:
        return zzak.zzu(this, new zzas(r3), r4, r5);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return zzak.zzv(this.zze);
    }

    public final String zzg() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final boolean zzj(String r3) {
        return this.zze.containsKey(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final zzao zzk(String r3) {
        Map r4 = this.zze;
        if (r4.containsKey(r3) == false) goto L7;
        return (zzao) r4.get(r3);
    L7:
        return zzao.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final void zzm(String r3, zzao r4) {
        if (r4 != null) goto L5;
        this.zze.remove(r3);
        return;
    L5:
        this.zze.put(r3, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public zzao zzt() {
        return this;
    }
}
