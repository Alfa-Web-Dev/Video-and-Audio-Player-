package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzoc implements Iterator {
    final /* synthetic */ zzoe zza;
    private int zzb;
    private boolean zzc;
    private Iterator zzd;

    /* synthetic */ zzoc(zzoe r3, byte[] r4) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = -1;
    }

    private final Iterator zza() {
        if (this.zzd != null) goto L6;
        this.zzd = this.zza.zzk().entrySet().iterator();
    L6:
        return this.zzd;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r3 = this.zzb + 1;
        zzoe r4 = this.zza;
        if (r3 >= r4.zzj()) goto L5;
        return true;
    L5:
        if (r4.zzk().isEmpty() == false) goto L7;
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
        zzoe r4 = this.zza;
        if (r3 >= r4.zzj()) goto L7;
        return (zzob) r4.zzi()[r3];
    L7:
        return (Map.Entry) zza().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzc == false) goto L11;
        this.zzc = false;
        zzoe r3 = this.zza;
        r3.zzh();
        int r4 = this.zzb;
        if (r4 >= r3.zzj()) goto L8;
        this.zzb = r4 - 1;
        r3.zzg(r4);
        return;
    L8:
        zza().remove();
        return;
    L11:
        throw new IllegalStateException("remove() was called before next()");
    }
}
