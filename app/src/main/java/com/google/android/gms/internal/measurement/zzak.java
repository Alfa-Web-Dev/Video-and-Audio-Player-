package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface zzak {
    static zzao zzu(zzak r3, zzao r4, zzg r5, List r6) {
        if (r3.zzj(r4.zzc()) == false) goto L11;
        zzao r7 = r3.zzk(r4.zzc());
        if ((r7 instanceof zzai) == false) goto L9;
        return ((zzai) r7).zza(r5, r6);
    L9:
        throw new IllegalArgumentException(String.format("%s is not a function", new Object[]{r4.zzc()}));
    L11:
        if ("hasOwnProperty".equals(r4.zzc()) == false) goto L19;
        zzh.zza("hasOwnProperty", 1, r6);
        if (r3.zzj(r5.zza((zzao) r6.get(0)).zzc()) == false) goto L17;
        return zzao.zzk;
    L17:
        return zzao.zzl;
    L19:
        throw new IllegalArgumentException(String.format("Object has no function %s", new Object[]{r4.zzc()}));
    }

    static Iterator zzv(Map r3) {
        return new zzaj(r3.keySet().iterator());
    }

    boolean zzj(String r3);

    zzao zzk(String r3);

    void zzm(String r3, zzao r4);
}
