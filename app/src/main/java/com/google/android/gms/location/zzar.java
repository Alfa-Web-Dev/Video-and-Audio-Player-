package com.google.android.gms.location;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes4.dex */
public final class zzar {
    public static int zza(int r3) {
        boolean r4 = true;
        if (r3 == 0) goto L9;
        if (r3 == 1) goto L9;
        if (r3 != 2) goto L8;
        r3 = 2;
        goto L9
    L8:
        r4 = false;
    L9:
        Preconditions.checkArgument(r4, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", new Object[]{Integer.valueOf(r3)});
        return r3;
    }

    public static String zzb(int r3) {
        if (r3 != 0) goto L4;
        return "THROTTLE_BACKGROUND";
    L4:
        if (r3 != 1) goto L6;
        return "THROTTLE_ALWAYS";
    L6:
        if (r3 != 2) goto L10;
        return "THROTTLE_NEVER";
    L10:
        throw new IllegalArgumentException();
    }
}
