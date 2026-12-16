package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaf implements zzao {
    private final boolean zza;

    public zzaf(Boolean r3) {
        if (r3 != null) goto L7;
        boolean r4 = false;
    L5:
        this.zza = r4;
        return;
    L7:
        r4 = r3.booleanValue();
        goto L5
    }

    public final boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzaf) == true) goto L9;
        return false;
    L9:
        if (this.zza != ((zzaf) r4).zza) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.zza).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return Boolean.toString(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzcA(String r3, zzg r4, List r5) {
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(r3) == false) goto L7;
        return new zzas(Boolean.toString(this.zza));
    L7:
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", new Object[]{Boolean.toString(this.zza), r3}));
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Double zzd() {
        if (true == this.zza) goto L5;
        double r3 = 0.0d;
    L7:
        return Double.valueOf(r3);
    L5:
        r3 = 1.0d;
        goto L7
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Boolean zze() {
        return Boolean.valueOf(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final Iterator zzf() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        return new zzaf(Boolean.valueOf(this.zza));
    }
}
