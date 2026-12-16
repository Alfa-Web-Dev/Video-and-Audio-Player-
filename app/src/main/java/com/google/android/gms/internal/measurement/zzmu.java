package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzmu implements Iterator {
    private final Iterator zza;

    public zzmu(Iterator r3) {
        this.zza = r3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry r3 = (Map.Entry) this.zza.next();
        if ((r3.getValue() instanceof zzmv) == true) goto L5;
        return r3;
    L5:
        return new zzmt(r3, null);
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
    }
}
