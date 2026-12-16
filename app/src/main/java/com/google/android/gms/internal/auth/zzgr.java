package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzgr implements Iterator {
    final /* synthetic */ zzgv zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /* synthetic */ zzgr(zzgv r3, zzgq r4) {
        this.zza = r3;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd != null) goto L6;
        this.zzd = zzgv.zzh(this.zza).entrySet().iterator();
    L6:
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if ((this.zzb + 1) >= zzgv.zzf(this.zza).size()) goto L5;
        return true;
    L5:
        if (zzgv.zzh(this.zza).isEmpty() == false) goto L7;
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
        if (r3 >= zzgv.zzf(this.zza).size()) goto L7;
        return (Map.Entry) zzgv.zzf(this.zza).get(this.zzb);
    L7:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc == false) goto L11;
        this.zzc = false;
        zzgv.zzi(this.zza);
        if (this.zzb >= zzgv.zzf(this.zza).size()) goto L8;
        zzgv r3 = this.zza;
        int r4 = this.zzb;
        this.zzb = r4 - 1;
        zzgv.zzd(r3, r4);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }
}
