package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzab {
    private zzaa zza;
    private zzaa zzb;
    private final List zzc;

    public zzab() {
        this.zza = new zzaa("", 0, null);
        this.zzb = new zzaa("", 0, null);
        this.zzc = new ArrayList();
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzab r3 = new zzab(this.zza.zzg());
        Iterator r4 = this.zzc.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        zzaa r5 = (zzaa) r4.next();
        r3.zzc.add(r5.zzg());
        goto L4
    L6:
        return r3;
    }

    public final zzaa zza() {
        return this.zza;
    }

    public final void zzb(zzaa r3) {
        this.zza = r3;
        this.zzb = r3.zzg();
        this.zzc.clear();
    }

    public final zzaa zzc() {
        return this.zzb;
    }

    public final void zzd(zzaa r3) {
        this.zzb = r3;
    }

    public final void zze(String r6, long r7, Map r9) {
        HashMap r3 = new HashMap();
        Iterator r4 = r9.keySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        String r5 = (String) r4.next();
        r3.put(r5, zzaa.zzh(r5, this.zza.zze(r5), r9.get(r5)));
        goto L4
    L6:
        this.zzc.add(new zzaa(r6, r7, r3));
    }

    public final List zzf() {
        return this.zzc;
    }

    public zzab(zzaa r3) {
        this.zza = r3;
        this.zzb = r3.zzg();
        this.zzc = new ArrayList();
    }
}
