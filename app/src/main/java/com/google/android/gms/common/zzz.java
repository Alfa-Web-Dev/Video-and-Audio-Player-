package com.google.android.gms.common;

/* JADX INFO: loaded from: classes3.dex */
final class zzz {
    static int zza(int r5) {
        int[] r3 = {1, 2, 3, 4, 5, 6};
        int r4 = 0;
    L3:
        if (r4 >= 6) goto L11;
        int r6 = r3[r4];
        int r7 = r6 - 1;
        if (r6 == 0) goto L10;
        if (r7 == r5) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        return r6;
    L10:
        throw null;
    L11:
        return 1;
    }
}
