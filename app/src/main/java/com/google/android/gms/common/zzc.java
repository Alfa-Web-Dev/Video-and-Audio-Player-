package com.google.android.gms.common;

import com.google.android.gms.common.internal.ShowFirstParty;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public final class zzc {
    static int zza(int r6) {
        int[] r3 = {1, 2, 3};
        int r4 = 0;
    L3:
        if (r4 >= 3) goto L11;
        int r5 = r3[r4];
        int r7 = r5 - 1;
        if (r5 == 0) goto L10;
        if (r7 == r6) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        return r5;
    L10:
        throw null;
    L11:
        return 1;
    }
}
