package com.google.android.gms.internal.cast;

/* JADX INFO: loaded from: classes3.dex */
public class zzfc {
    zzfc() {
    }

    static int zza(int r3, int r4) {
        if (r4 < 0) goto L10;
        int r5 = (r3 + (r3 >> 1)) + 1;
        if (r5 >= r4) goto L6;
        int r6 = Integer.highestOneBit(r4 - 1);
        r5 = r6 + r6;
    L6:
        if (r5 >= 0) goto L11;
        return Integer.MAX_VALUE;
    L11:
        return r5;
    L10:
        throw new AssertionError("cannot store more than MAX_VALUE elements");
    }
}
