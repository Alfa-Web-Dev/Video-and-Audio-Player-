package com.google.android.gms.internal.base;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
public final class zak {
    public static final int zaa = 0;
    private static volatile boolean zab = false;

    static {
        if (Build.VERSION.SDK_INT < 31) goto L5;
        int r3 = 33554432;
    L6:
        zaa = r3;
        return;
    L5:
        r3 = 0;
        goto L6
    }

    public static PendingIntent zaa(Context r3, int r4, Intent r5, int r6) {
        return PendingIntent.getActivity(r3, r4, r5, r6);
    }
}
