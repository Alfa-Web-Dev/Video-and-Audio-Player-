package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzad implements Iterator {
    final /* synthetic */ zzae zza;
    private int zzb;

    zzad(zzae r3) {
        Objects.requireNonNull(r3);
        this.zza = r3;
        this.zzb = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzae r3 = this.zza;
        if (this.zzb >= r3.zzh()) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzae r3 = this.zza;
        if (this.zzb >= r3.zzh()) goto L6;
        int r4 = this.zzb;
        this.zzb = r4 + 1;
        return r3.zzl(r4);
    L6:
        int r5 = this.zzb;
        StringBuilder r6 = new StringBuilder(String.valueOf(r5).length() + 21);
        r6.append("Out of bounds index: ");
        r6.append(r5);
        throw new NoSuchElementException(r6.toString());
    }
}
