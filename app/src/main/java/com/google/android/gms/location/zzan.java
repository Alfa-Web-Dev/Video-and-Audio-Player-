package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class zzan {
    public static int zza(int r3) {
        boolean r4 = true;
        if (r3 != 100) goto L5;
    L12:
        Preconditions.checkArgument(r4, "priority %d must be a Priority.PRIORITY_* constant", new Object[]{Integer.valueOf(r3)});
        return r3;
    L5:
        if (r3 == 102) goto L12;
        if (r3 == 104) goto L12;
        if (r3 != 105) goto L11;
        r3 = 105;
        goto L12
    L11:
        r4 = false;
        goto L12
    }

    public static String zzb(int r3) {
        if (r3 != 100) goto L5;
        return "HIGH_ACCURACY";
    L5:
        if (r3 != 102) goto L7;
        return "BALANCED_POWER_ACCURACY";
    L7:
        if (r3 != 104) goto L9;
        return "LOW_POWER";
    L9:
        if (r3 != 105) goto L13;
        return "PASSIVE";
    L13:
        throw new IllegalArgumentException();
    }
}
