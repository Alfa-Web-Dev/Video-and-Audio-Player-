package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzi {
    public static zzao zza(Object r5) {
        if (r5 != null) goto L6;
        return zzao.zzg;
    L6:
        if ((r5 instanceof String) == false) goto L10;
        return new zzas((String) r5);
    L10:
        if ((r5 instanceof Double) == false) goto L14;
        return new zzah((Double) r5);
    L14:
        if ((r5 instanceof Long) == false) goto L18;
        return new zzah(Double.valueOf(((Long) r5).doubleValue()));
    L18:
        if ((r5 instanceof Integer) == false) goto L22;
        return new zzah(Double.valueOf(((Integer) r5).doubleValue()));
    L22:
        if ((r5 instanceof Boolean) == false) goto L26;
        return new zzaf((Boolean) r5);
    L26:
        if ((r5 instanceof Map) == false) goto L38;
        zzal r3 = new zzal();
        Map r6 = (Map) r5;
        Iterator r4 = r6.keySet().iterator();
    L29:
        if (r4.hasNext() == false) goto L36;
        Object r7 = r4.next();
        zzao r8 = zza(r6.get(r7));
        if (r7 == null) goto L29;
        if ((r7 instanceof String) == true) goto L35;
        r7 = r7.toString();
    L35:
        r3.zzm((String) r7, r8);
        goto L29
    L36:
        return r3;
    L38:
        if ((r5 instanceof List) == false) goto L45;
        zzae r9 = new zzae();
        Iterator r10 = ((List) r5).iterator();
    L41:
        if (r10.hasNext() == false) goto L43;
        zzao r11 = zza(r10.next());
        r9.zzn(r9.zzh(), r11);
        goto L41
    L43:
        return r9;
    L45:
        throw new IllegalArgumentException("Invalid value type");
    }

    public static zzao zzb(zzje r3) {
        if (r3 == null) goto L4;
        int r4 = r3.zzj() - 1;
        if (r4 == 1) goto L34;
        if (r4 == 2) goto L28;
        if (r4 == 3) goto L22;
        if (r4 != 4) goto L20;
        List r5 = r3.zza();
        ArrayList r6 = new ArrayList();
        Iterator r7 = r5.iterator();
    L15:
        if (r7.hasNext() == false) goto L18;
        r6.add(zzb((zzje) r7.next()));
        goto L15
    L18:
        return new zzap(r3.zzb(), r6);
    L20:
        throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
    L22:
        if (r3.zze() == false) goto L26;
        return new zzaf(Boolean.valueOf(r3.zzf()));
    L26:
        return new zzaf(null);
    L28:
        if (r3.zzg() == false) goto L32;
        return new zzah(Double.valueOf(r3.zzh()));
    L32:
        return new zzah(null);
    L34:
        if (r3.zzc() == false) goto L38;
        return new zzas(r3.zzd());
    L38:
        return zzao.zzm;
    L4:
        return zzao.zzf;
    }
}
