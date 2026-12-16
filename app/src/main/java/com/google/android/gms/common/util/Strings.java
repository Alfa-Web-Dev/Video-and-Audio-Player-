package com.google.android.gms.common.util;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
@KeepForSdk
public class Strings {
    private static final Pattern zza = null;

    static {
        zza = Pattern.compile("\\$\\{(.*?)\\}");
    }

    private Strings() {
    }

    @Nullable
    @KeepForSdk
    public static String emptyToNull(@Nullable String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return null;
    L6:
        return r3;
    }

    @KeepForSdk
    public static boolean isEmptyOrWhitespace(@Nullable String r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.trim().isEmpty() == true) goto L10;
        return false;
    L10:
        return true;
    }
}
