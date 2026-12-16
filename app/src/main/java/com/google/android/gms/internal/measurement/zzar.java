package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzar implements Iterator {
    final /* synthetic */ zzas zza;
    private int zzb;

    zzar(zzas r3) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String r3 = this.zza.zzb();
        if (this.zzb >= r3.length()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzas r3 = this.zza;
        String r4 = r3.zzb();
        int r5 = this.zzb;
        if (r5 >= r4.length()) goto L7;
        this.zzb = r5 + 1;
        return new zzas(String.valueOf(r3.zzb().charAt(r5)));
    L7:
        throw new NoSuchElementException();
    }
}
