package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzaq implements Iterator {
    final /* synthetic */ zzas zza;
    private int zzb;

    zzaq(zzas r3) {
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
        String r3 = this.zza.zzb();
        int r4 = this.zzb;
        if (r4 >= r3.length()) goto L7;
        this.zzb = r4 + 1;
        return new zzas(String.valueOf(r4));
    L7:
        throw new NoSuchElementException();
    }
}
