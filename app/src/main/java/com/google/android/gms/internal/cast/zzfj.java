package com.google.android.gms.internal.cast;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfj {
    Object[] zza;
    int zzb;
    zzfi zzc;

    public zzfj() {
        this(4);
    }

    private final void zzb(int r3) {
        Object[] r4 = this.zza;
        int r5 = r4.length;
        int r6 = r3 + r3;
        if (r6 <= r5) goto L6;
        this.zza = Arrays.copyOf(r4, zzfc.zza(r5, r6));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzfj zza(Iterable r6) {
        if ((r6 instanceof Collection) == false) goto L5;
        zzb(this.zzb + r6.size());
    L5:
        Iterator r7 = r6.iterator();
    L7:
        if (r7.hasNext() == false) goto L9;
        Map.Entry r3 = (Map.Entry) r7.next();
        Object r4 = r3.getKey();
        Object r5 = r3.getValue();
        zzb(this.zzb + 1);
        zzey.zza(r4, r5);
        Object[] r8 = this.zza;
        int r9 = this.zzb;
        int r10 = r9 + r9;
        r8[r10] = r4;
        r8[r10 + 1] = r5;
        this.zzb = r9 + 1;
        goto L7
    L9:
        return this;
    }

    zzfj(int r3) {
        this.zza = new Object[r3 + r3];
        this.zzb = 0;
    }
}
