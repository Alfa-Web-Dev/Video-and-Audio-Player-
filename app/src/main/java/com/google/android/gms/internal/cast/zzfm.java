package com.google.android.gms.internal.cast;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
final class zzfm extends zzfx {
    boolean zza;
    final /* synthetic */ Object zzb;

    zzfm(Object r3) {
        this.zzb = r3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza == true) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zza == true) goto L7;
        this.zza = true;
        return this.zzb;
    L7:
        throw new NoSuchElementException();
    }
}
