package com.google.android.gms.internal.measurement;

import com.google.common.annotations.VisibleForTesting;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg {

    @VisibleForTesting
    public final zzg zza;

    @VisibleForTesting
    final zzaw zzb;

    @VisibleForTesting
    final Map zzc;

    @VisibleForTesting
    final Map zzd;

    public zzg(zzg r3, zzaw r4) {
        this.zzc = new HashMap();
        this.zzd = new HashMap();
        this.zza = r3;
        this.zzb = r4;
    }

    public final zzao zza(zzao r3) {
        return this.zzb.zzb(this, r3);
    }

    public final zzao zzb(zzae r4) {
        zzao r3 = zzao.zzf;
        Iterator r5 = r4.zzg();
    L4:
        if (r5.hasNext() == false) goto L7;
        int r6 = ((Integer) r5.next()).intValue();
        r3 = this.zzb.zzb(this, r4.zzl(r6));
        if ((r3 instanceof zzag) == false) goto L4;
    L7:
        return r3;
    }

    public final zzg zzc() {
        return new zzg(this, this.zzb);
    }

    public final boolean zzd(String r3) {
        if (this.zzc.containsKey(r3) == false) goto L6;
        return true;
    L6:
        zzg r4 = this.zza;
        if (r4 != null) goto L9;
        return false;
    L9:
        return r4.zzd(r3);
    }

    public final void zze(String r4, zzao r5) {
        Map r3 = this.zzc;
        if (r3.containsKey(r4) == true) goto L12;
        zzg r6 = this.zza;
        if (r6 == null) goto L12;
        if (r6.zzd(r4) == false) goto L12;
        r6.zze(r4, r5);
        return;
    L12:
        if (this.zzd.containsKey(r4) == false) goto L14;
        return;
    L14:
        if (r5 != null) goto L17;
        r3.remove(r4);
        return;
    L17:
        r3.put(r4, r5);
    }

    public final void zzf(String r3, zzao r4) {
        if (this.zzd.containsKey(r3) == false) goto L5;
        return;
    L5:
        if (r4 != null) goto L8;
        this.zzc.remove(r3);
        return;
    L8:
        this.zzc.put(r3, r4);
    }

    public final void zzg(String r3, zzao r4) {
        zzf(r3, r4);
        this.zzd.put(r3, Boolean.TRUE);
    }

    public final zzao zzh(String r3) {
        Map r4 = this.zzc;
        if (r4.containsKey(r3) == true) goto L5;
        zzg r5 = this.zza;
        if (r5 == null) goto L11;
        return r5.zzh(r3);
    L11:
        throw new IllegalArgumentException(String.format("%s is not defined", new Object[]{r3}));
    L5:
        return (zzao) r4.get(r3);
    }
}
