package com.google.android.gms.internal.cloudmessaging;

import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zza {
    public static final int zza = 0;

    static {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r3 = 33554432;
    L6:
        zza = r3;
        return;
    L5:
        r3 = 0;
        goto L6
    }
}
