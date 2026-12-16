package com.google.android.gms.internal.measurement;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class zzal implements zzao, zzak {

    @VisibleForTesting
    final Map zza;

    public zzal() {
        this.zza = new HashMap();
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L6;
        return true;
    L6:
        if ((r3 instanceof zzal) == true) goto L10;
        return false;
    L10:
        return this.zza.equals(((zzal) r3).zza);
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        StringBuilder r3 = new StringBuilder("{");
        Map r4 = this.zza;
        if (r4.isEmpty() == true) goto L9;
        Iterator r5 = r4.keySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L8;
        String r6 = (String) r5.next();
        r3.append(String.format("%s: %s,", new Object[]{r6, r4.get(r6)}));
        goto L6
    L8:
        r3.deleteCharAt(r3.lastIndexOf(","));
    L9:
        r3.append("}");
        return r3.toString();
    }

    public final List zzb() {
        return new ArrayList(this.zza.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public zzao zzcA(String r3, zzg r4, List r5) {
        if (InAppPurchaseConstants.METHOD_TO_STRING.equals(r3) == false) goto L7;
        return new zzas(toString());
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
        return zzak.zzv(this.zza);
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final boolean zzj(String r3) {
        return this.zza.containsKey(r3);
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final zzao zzk(String r3) {
        Map r4 = this.zza;
        if (r4.containsKey(r3) == false) goto L7;
        return (zzao) r4.get(r3);
    L7:
        return zzao.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzak
    public final void zzm(String r3, zzao r4) {
        if (r4 != null) goto L5;
        this.zza.remove(r3);
        return;
    L5:
        this.zza.put(r3, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        zzal r3 = new zzal();
        Iterator r4 = this.zza.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry r5 = (Map.Entry) r4.next();
        if ((r5.getValue() instanceof zzak) == true) goto L7;
        r3.zza.put((String) r5.getKey(), ((zzao) r5.getValue()).zzt());
        goto L4
    L7:
        r3.zza.put((String) r5.getKey(), (zzao) r5.getValue());
        goto L4
    L9:
        return r3;
    }
}
