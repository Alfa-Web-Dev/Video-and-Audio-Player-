package org.chromium.base;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class zzn {
    public static void a(String r3, String r4, Object... r5) {
        if (Log.isLoggable(r3, 3) == false) goto L10;
        Throwable r6 = d(r5);
        String r7 = c(r4, r6, r5);
        String r8 = "cn_".concat(String.valueOf(r3));
        if (r6 == null) goto L8;
        Log.d(r8, r7, r6);
        return;
    L8:
        Log.d(r8, r7);
        return;
    }

    public static void b(String r3, String r4, Object... r5) {
        if (Log.isLoggable(r3, 2) == false) goto L10;
        Throwable r6 = d(r5);
        String r7 = c(r4, r6, r5);
        String r8 = "cn_".concat(String.valueOf(r3));
        if (r6 == null) goto L8;
        Log.v(r8, r7, r6);
        return;
    L8:
        Log.v(r8, r7);
        return;
    }

    private static String c(String r3, Throwable r4, Object[] r5) {
        if (r4 != null) goto L6;
        if (r5.length <= 0) goto L6;
    L8:
        return String.format(Locale.US, r3, r5);
    L6:
        if (r5.length > 1) goto L8;
        return r3;
    }

    private static Throwable d(Object[] r3) {
        int r4 = r3.length;
        if (r4 == 0) goto L11;
        Object r5 = r3[r4 - 1];
        if ((r5 instanceof Throwable) == true) goto L8;
        return null;
    L8:
        return (Throwable) r5;
    L11:
        return null;
    }
}
