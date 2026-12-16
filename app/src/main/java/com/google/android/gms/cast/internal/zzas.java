package com.google.android.gms.cast.internal;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class zzas {
    public static boolean zza(Context r3) {
        if (ContextCompat.checkSelfPermission(r3, "android.permission.ACCESS_NETWORK_STATE") != 0) goto L6;
        return true;
    L6:
        return false;
    }
}
