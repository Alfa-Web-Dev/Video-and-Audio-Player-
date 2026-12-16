package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public class zzbw {
    zzbw() {
    }

    static int zza(int r3, int r4) {
        if (r4 < 0) goto L12;
        if (r4 > r3) goto L5;
        return r3;
    L5:
        int r5 = (r3 + (r3 >> 1)) + 1;
        if (r5 >= r4) goto L8;
        int r6 = Integer.highestOneBit(r4 - 1);
        r5 = r6 + r6;
    L8:
        if (r5 >= 0) goto L13;
        return Integer.MAX_VALUE;
    L13:
        return r5;
    L12:
        throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
    }
}
