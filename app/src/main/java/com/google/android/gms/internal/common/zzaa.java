package com.google.android.gms.internal.common;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
class zzaa extends zzab {
    Object[] zza;
    int zzb;
    boolean zzc;

    zzaa(int r3) {
        this.zza = new Object[4];
        this.zzb = 0;
    }

    public final zzaa zza(Object r5) {
        r5.getClass();
        int r3 = this.zza.length;
        int r4 = this.zzb;
        int r6 = r4 + 1;
        if (r6 < 0) goto L18;
        if (r6 > r3) goto L6;
        int r7 = r3;
    L11:
        if (r7 <= r3) goto L13;
    L14:
        this.zza = Arrays.copyOf(this.zza, r7);
        this.zzc = false;
    L15:
        Object[] r8 = this.zza;
        int r9 = this.zzb;
        this.zzb = r9 + 1;
        r8[r9] = r5;
        return this;
    L13:
        if (this.zzc == false) goto L15;
    L6:
        r7 = ((r3 >> 1) + r3) + 1;
        if (r7 >= r6) goto L9;
        int r10 = Integer.highestOneBit(r4);
        r7 = r10 + r10;
    L9:
        if (r7 >= 0) goto L11;
        r7 = Integer.MAX_VALUE;
        goto L11
    L18:
        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
    }
}
