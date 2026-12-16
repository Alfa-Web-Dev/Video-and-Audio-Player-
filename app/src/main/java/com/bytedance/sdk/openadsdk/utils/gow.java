package com.bytedance.sdk.openadsdk.utils;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class gow {
    public static boolean qam() {
        int r3 = Build.VERSION.SDK_INT;
        if (r3 < 33) goto L5;
        return true;
    L5:
        if (r3 >= 32) goto L7;
        return false;
    L7:
        if (qam("T", Build.VERSION.CODENAME) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean qam(String r3, String r4) {
        if ("REL".equals(r4) == false) goto L5;
        return false;
    L5:
        Locale r5 = Locale.ROOT;
        if (r4.toUpperCase(r5).compareTo(r3.toUpperCase(r5)) < 0) goto L9;
        return true;
    L9:
        return false;
    }
}
