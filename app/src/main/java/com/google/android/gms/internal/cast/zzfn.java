package com.google.android.gms.internal.cast;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfn {
    static Object zza(@CheckForNull Object r3, int r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException("at index " + r4);
    }

    static Object[] zzb(Object[] r3, int r4) {
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        zza(r3[r5], r5);
        r5 = r5 + 1;
        goto L3
    L5:
        return r3;
    }
}
