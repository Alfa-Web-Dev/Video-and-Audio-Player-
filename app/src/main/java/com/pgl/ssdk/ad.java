package com.pgl.ssdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.LocaleList;
import android.provider.Settings;
import java.lang.reflect.Method;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class ad {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static double f58611a = -1.0d;

    static {
    }

    public static String a() {
        return LocaleList.getDefault().get(0).getLanguage();
    }

    public static String b() {
        String r3 = TimeZone.getDefault().getDisplayName(false, 0);     // Catch: Throwable -> L4
    L5:
        if (r3 != null) goto L9;
        return "";
    L9:
        return r3.trim();
    L4:
        r3 = null;
        goto L5
    }

    public static String c() {
        return "";
    }

    public static String a(Context r3) {
        String r4 = Settings.Secure.getString(r3.getContentResolver(), "android_id");     // Catch: Throwable -> L4
    L5:
        if (r4 != null) goto L9;
        return "";
    L9:
        return r4.trim();
    L4:
        r4 = null;
        goto L5
    }

    public static String b(Context r5) {
        double r3 = f58611a;
        double r4 = 0.0d;
        if (r3 < 0.0d) goto L12;
        int r6 = (int) r3;
    L6:
        return Integer.toString(r6);
    L12:
        Class<?> r7 = Class.forName("com.android.internal.os.PowerProfile");     // Catch: Throwable -> L11
        Object r8 = r7.getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r5});     // Catch: Throwable -> L11
        Method r9 = r7.getDeclaredMethod("getAveragePower", new Class[]{String.class});     // Catch: Throwable -> L11
        r9.setAccessible(true);     // Catch: Throwable -> L11
        r4 = ((Double) r9.invoke(r8, new Object[]{"battery.capacity"})).doubleValue();     // Catch: Throwable -> L11
    L10:
        f58611a = r4;
        r6 = (int) r4;
        goto L6
    }

    @SuppressLint({"MissingPermission"})
    public static String c(Context r3) {
        return "";
    }
}
