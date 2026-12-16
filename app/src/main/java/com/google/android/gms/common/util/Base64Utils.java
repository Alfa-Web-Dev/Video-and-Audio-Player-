package com.google.android.gms.common.util;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public final class Base64Utils {
    public Base64Utils() {
    }

    @NonNull
    @KeepForSdk
    public static byte[] decode(@NonNull String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return Base64.decode(r3, 0);
    }

    @NonNull
    @KeepForSdk
    public static byte[] decodeUrlSafe(@NonNull String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return Base64.decode(r3, 10);
    }

    @NonNull
    @KeepForSdk
    public static byte[] decodeUrlSafeNoPadding(@NonNull String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return Base64.decode(r3, 11);
    }

    @NonNull
    @KeepForSdk
    public static String encode(@NonNull byte[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return Base64.encodeToString(r3, 0);
    }

    @NonNull
    @KeepForSdk
    public static String encodeUrlSafe(@NonNull byte[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return Base64.encodeToString(r3, 10);
    }

    @NonNull
    @KeepForSdk
    public static String encodeUrlSafeNoPadding(@NonNull byte[] r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return Base64.encodeToString(r3, 11);
    }
}
