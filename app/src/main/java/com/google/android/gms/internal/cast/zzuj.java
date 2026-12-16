package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzuj implements Iterator {
    final /* synthetic */ zzun zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /* synthetic */ zzuj(zzun r3, zzui r4) {
        this.zza = r3;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd != null) goto L6;
        this.zzd = zzun.zzh(this.zza).entrySet().iterator();
    L6:
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if ((this.zzb + 1) >= zzun.zzf(this.zza).size()) goto L5;
        return true;
    L5:
        if (zzun.zzh(this.zza).isEmpty() == false) goto L7;
    L9:
        return false;
    L7:
        if (zza().hasNext() == false) goto L9;
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int r3 = this.zzb + 1;
        this.zzb = r3;
        if (r3 >= zzun.zzf(this.zza).size()) goto L7;
        return (Map.Entry) zzun.zzf(this.zza).get(this.zzb);
    L7:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc == false) goto L11;
        this.zzc = false;
        zzun.zzi(this.zza);
        if (this.zzb >= zzun.zzf(this.zza).size()) goto L8;
        zzun r3 = this.zza;
        int r4 = this.zzb;
        this.zzb = r4 - 1;
        zzun.zzd(r3, r4);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }
}
