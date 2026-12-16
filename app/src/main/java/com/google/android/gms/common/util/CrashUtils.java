package com.google.android.gms.common.util;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class CrashUtils {
    private static final String[] zza = null;

    static {
        zza = new String[]{"android.", "com.android.", "dalvik.", "java.", "javax."};
    }

    public CrashUtils() {
    }

    @KeepForSdk
    public static boolean addDynamiteErrorToDropBox(@NonNull Context r3, @NonNull Throwable r4) {
        Preconditions.checkNotNull(r3);     // Catch: Exception -> L4
        Preconditions.checkNotNull(r4);     // Catch: Exception -> L4
        return false;
    L4:
        e = move-exception;
        Log.e("CrashUtils", "Error adding exception to DropBox!", e);
        return false;
    }
}
