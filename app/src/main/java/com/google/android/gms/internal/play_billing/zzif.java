package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzif implements Iterator {
    final /* synthetic */ zzii zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /* synthetic */ zzif(zzii r3, zzih r4) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd != null) goto L6;
        this.zzd = zzii.zzh(this.zza).entrySet().iterator();
    L6:
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r3 = this.zzb + 1;
        zzii r4 = this.zza;
        if (r3 >= zzii.zzb(r4)) goto L5;
        return true;
    L5:
        if (zzii.zzh(r4).isEmpty() == false) goto L7;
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
        zzii r4 = this.zza;
        if (r3 >= zzii.zzb(r4)) goto L7;
        return (zzie) zzii.zzk(r4)[r3];
    L7:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc == false) goto L11;
        this.zzc = false;
        zzii r3 = this.zza;
        zzii.zzi(r3);
        int r4 = this.zzb;
        if (r4 >= zzii.zzb(r3)) goto L8;
        this.zzb = r4 - 1;
        zzii.zze(r3, r4);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }
}
