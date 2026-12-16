package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
final class zzac implements Iterator {
    final /* synthetic */ Iterator zza;
    final /* synthetic */ Iterator zzb;

    zzac(zzae r3, Iterator r4, Iterator r5) {
        this.zza = r4;
        this.zzb = r5;
        Objects.requireNonNull(r3);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza.hasNext() == false) goto L7;
        return true;
    L7:
        return this.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator r3 = this.zza;
        if (r3.hasNext() == true) goto L5;
        Iterator r4 = this.zzb;
        if (r4.hasNext() == false) goto L11;
        return new zzas((String) r4.next());
    L11:
        throw new NoSuchElementException();
    L5:
        return new zzas(((Integer) r3.next()).toString());
    }
}
