package com.google.android.gms.common.util;

import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public final class zze {
    public static boolean zza() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L6;
        return true;
    L6:
        return false;
    }
}
