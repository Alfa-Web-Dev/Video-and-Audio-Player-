package com.google.android.gms.internal.measurement;

import com.google.common.annotations.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzan extends zzai implements zzak {

    @VisibleForTesting
    protected final List zza;

    @VisibleForTesting
    protected final List zzb;

    @VisibleForTesting
    protected zzg zzc;

    private zzan(zzan r3) {
        super(r3.zzd);
        ArrayList r4 = new ArrayList(r3.zza.size());
        this.zza = r4;
        r4.addAll(r3.zza);
        ArrayList r5 = new ArrayList(r3.zzb.size());
        this.zzb = r5;
        r5.addAll(r3.zzb);
        this.zzc = r3.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzao zza(zzg r5, List r6) {
        zzg r3 = this.zzc.zzc();
        int r4 = 0;
    L3:
        List r7 = this.zza;
        if (r4 >= r7.size()) goto L10;
        if (r4 >= r6.size()) goto L8;
        r3.zzf((String) r7.get(r4), r5.zza((zzao) r6.get(r4)));
    L9:
        r4 = r4 + 1;
        goto L3
    L8:
        r3.zzf((String) r7.get(r4), zzao.zzf);
        goto L9
    L10:
        Iterator r8 = this.zzb.iterator();
    L12:
        if (r8.hasNext() == false) goto L21;
        zzao r9 = (zzao) r8.next();
        zzao r10 = r3.zza(r9);
        if ((r10 instanceof zzap) == false) goto L17;
        r10 = r3.zza(r9);
    L17:
        if ((r10 instanceof zzag) == false) goto L12;
        return ((zzag) r10).zzb();
    L21:
        return zzao.zzf;
    }

    @Override // com.google.android.gms.internal.measurement.zzai, com.google.android.gms.internal.measurement.zzao
    public final zzao zzt() {
        return new zzan(this);
    }

    public zzan(String r3, List r4, List r5, zzg r6) {
        super(r3);
        this.zza = new ArrayList();
        this.zzc = r6;
        if (r4.isEmpty() == true) goto L8;
        Iterator r7 = r4.iterator();
    L6:
        if (r7.hasNext() == false) goto L8;
        zzao r8 = (zzao) r7.next();
        this.zza.add(r8.zzc());
    L8:
        this.zzb = new ArrayList(r5);
    }
}
