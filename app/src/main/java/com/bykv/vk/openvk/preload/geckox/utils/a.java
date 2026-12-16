package com.bykv.vk.openvk.preload.geckox.utils;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.apm.insight.l.o;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f25834a;

    public static String a(Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionName;
    L4:
        e = move-exception;
        GeckoLogger.w("gecko-debug-tag", "getVersion:", e);
        return "null";
    }

    public static String b(Context r3) {
        PackageManager r4 = r3.getPackageManager();     // Catch: Throwable -> L8
        ApplicationInfo r5 = r4.getApplicationInfo(r3.getPackageName(), 0);     // Catch: Throwable -> L8
        if (r5 != null) goto L6;
        return "";
    L6:
        return r5.loadLabel(r4).toString();
    L8:
        th = move-exception;
        GeckoLogger.w("gecko-debug-tag", "getApplicationName:", th);
        return "";
    }

    private static String c() {
        Method r3 = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);     // Catch: Throwable -> L7
        r3.setAccessible(true);     // Catch: Throwable -> L7
        Object r4 = r3.invoke(null, null);     // Catch: Throwable -> L7
        if ((r4 instanceof String) == false) goto L9;
        return (String) r4;
    L9:
        return null;
    L7:
        th = move-exception;
        th.printStackTrace();
        return null;
    }

    public static String a() {
        if (TextUtils.isEmpty(f25834a) == false) goto L5;
        String r3 = b();
        f25834a = r3;
        if (TextUtils.isEmpty(r3) == false) goto L9;
        String r4 = c();
        f25834a = r4;
        if (TextUtils.isEmpty(r4) == true) goto L15;
        return f25834a;
    L15:
        return f25834a;
    L9:
        return f25834a;
    L5:
        return f25834a;
    }

    private static String b() {
        if (Build.VERSION.SDK_INT < 28) goto L12;
        return o.a();
    L6:
        e = move-exception;
        e.printStackTrace();
        return null;
    L12:
        return null;
    }

    public static void a(Throwable r3) {
        GeckoLogger.w("gecko-debug-tag", "throwIfDebug:", r3);
    }
}
