package com.google.android.gms.internal.common;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzk implements Iterator {
    private Object zza;
    private int zzb;

    protected zzk() {
        this.zzb = 2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zzb == 4) goto L5;
        boolean r3 = true;
    L6:
        zzr.zza(r3);
        int r4 = this.zzb;
        int r5 = r4 - 1;
        if (r4 == 0) goto L18;
        if (r5 != 0) goto L10;
        return true;
    L10:
        if (r5 == 2) goto L15;
        this.zzb = 4;
        this.zza = zza();
        if (this.zzb == 3) goto L15;
        this.zzb = 1;
        return true;
    L15:
        return false;
    L18:
        throw null;
    L5:
        r3 = false;
        goto L6
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (hasNext() == false) goto L7;
        this.zzb = 2;
        Object r3 = this.zza;
        this.zza = null;
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    protected abstract Object zza();

    protected final Object zzb() {
        this.zzb = 3;
        return null;
    }
}
