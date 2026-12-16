package com.google.android.gms.internal.common;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw {
    private final zzp zza;
    private final boolean zzb;
    private final zzu zzc;

    private zzw(zzu r3, boolean r4, zzp r5, int r6) {
        this.zzc = r3;
        this.zzb = r4;
        this.zza = r5;
    }

    public static zzw zza(zzp r4) {
        return new zzw(new zzu(r4), false, zzo.zza, Integer.MAX_VALUE);
    }

    public final zzw zzb() {
        zzp r3 = this.zza;
        return new zzw(this.zzc, true, r3, Integer.MAX_VALUE);
    }

    public final Iterable zzc(CharSequence r3) {
        return new zzt(this, r3);
    }

    public final List zzd(CharSequence r3) {
        r3.getClass();
        Iterator r4 = this.zzc.zza(this, r3);
        ArrayList r5 = new ArrayList();
    L4:
        if (r4.hasNext() == false) goto L7;
        r5.add((String) r4.next());
        goto L4
    L7:
        return Collections.unmodifiableList(r5);
    }

    final /* synthetic */ Iterator zze(CharSequence r3) {
        return this.zzc.zza(this, r3);
    }

    final /* synthetic */ zzp zzf() {
        return this.zza;
    }

    final /* synthetic */ boolean zzg() {
        return this.zzb;
    }
}
