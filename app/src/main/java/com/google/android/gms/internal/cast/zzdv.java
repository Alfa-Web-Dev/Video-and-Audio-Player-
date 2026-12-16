package com.google.android.gms.internal.cast;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* JADX INFO: loaded from: classes3.dex */
final class zzdv {
    @ChecksSdkIntAtLeast(api = 33)
    static boolean zza() {
        if (Build.VERSION.SDK_INT < 33) goto L6;
        return true;
    L6:
        return false;
    }
}
