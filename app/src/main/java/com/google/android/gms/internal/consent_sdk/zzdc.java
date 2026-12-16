package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzdc implements Iterator {
    private Object zza;
    private int zzb;

    protected zzdc() {
        this.zzb = 2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int r3 = this.zzb;
        if (r3 == 4) goto L19;
        int r4 = r3 - 1;
        if (r3 == 0) goto L17;
        if (r4 != 0) goto L9;
        return true;
    L9:
        if (r4 == 2) goto L14;
        this.zzb = 4;
        this.zza = zza();
        if (this.zzb == 3) goto L14;
        this.zzb = 1;
        return true;
    L14:
        return false;
    L17:
        throw null;
    L19:
        throw new IllegalStateException();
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
