package com.pgl.ssdk;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f58608a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f58609b = -1;

    static {
    }

    @SuppressLint({"PrivateApi"})
    public static Application a() {
    L7:
        return null;
    L5:
        return (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
    }

    public static String b() {
        if (Build.VERSION.SDK_INT < 28) goto L16;
        return com.apm.insight.l.o.a();
    L16:
        Method r3 = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);     // Catch: Throwable -> L15
        r3.setAccessible(true);     // Catch: Throwable -> L15
        Object r4 = r3.invoke(null, null);     // Catch: Throwable -> L15
        if ((r4 instanceof String) == false) goto L14;
        return (String) r4;
    L14:
        return null;
    }

    public static String c() {
        String r3 = Environment.getDataDirectory().getPath();     // Catch: Throwable -> L4
    L5:
        if (r3 != null) goto L9;
        return "";
    L9:
        return r3.trim();
    L4:
        r3 = null;
        goto L5
    }

    public static String d() {
        String r3 = Environment.getExternalStorageDirectory().getAbsolutePath();     // Catch: Throwable -> L4
    L5:
        if (r3 != null) goto L9;
        return "";
    L9:
        return r3.trim();
    L4:
        r3 = null;
        goto L5
    }

    public static String e(Context r3) {
        String r4 = r3.getFilesDir().getAbsolutePath();     // Catch: Throwable -> L4
    L5:
        if (r4 != null) goto L9;
        return "";
    L9:
        return r4.trim();
    L4:
        r4 = null;
        goto L5
    }

    public static String f(Context r3) {
        String r4 = r3.getPackageName();     // Catch: Throwable -> L4
    L5:
        if (r4 != null) goto L9;
        return "";
    L9:
        return r4.trim();
    L4:
        r4 = null;
        goto L5
    }

    public static String g(Context r3) {
        String r4 = r3.getPackageResourcePath();     // Catch: Throwable -> L4
    L5:
        if (r4 != null) goto L9;
        return "";
    L9:
        return r4.trim();
    L4:
        r4 = null;
        goto L5
    }

    public static int h(Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;
    L5:
        return 0;
    }

    public static String i(Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionName;
    L4:
        return "";
    }

    public static boolean j(Context r5) {
        PackageManager r3 = r5.getPackageManager();     // Catch: Throwable -> L15
        Intent r4 = new Intent("android.intent.action.MAIN", null);     // Catch: Throwable -> L15
        r4.addCategory("android.intent.category.LAUNCHER");     // Catch: Throwable -> L15
        r4.setPackage(r5.getPackageName());     // Catch: Throwable -> L15
        List<ResolveInfo> r6 = r3.queryIntentActivities(r4, 0);     // Catch: Throwable -> L15
        if (r6 != null) goto L6;
    L14:
        return false;
    L6:
        if (r6.isEmpty() == true) goto L14;
        ResolveInfo r7 = r6.get(0);     // Catch: Throwable -> L15
        if (r7 == null) goto L14;
        ActivityInfo r8 = r7.activityInfo;     // Catch: Throwable -> L15
        int r9 = r3.getComponentEnabledSetting(new ComponentName(r8.packageName, r8.name));     // Catch: Throwable -> L15
        if (r9 == 0) goto L13;
        if (r9 == 1) goto L13;
        return false;
    L13:
        return true;
    L15:
        return true;
    }

    public static int k(Context r3) {
        PackageManager r4 = r3.getPackageManager();
        String r5 = r3.getPackageName();
        Intent r6 = new Intent("android.net.VpnService");
        r6.setPackage(r5);
        Iterator<ResolveInfo> r7 = r4.queryIntentServices(r6, 128).iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        if (r7.next().serviceInfo.packageName.equals(r5) == false) goto L4;
        int r8 = 1;
    L9:
        if (r8 == 1) goto L15;
        return -1;
    L15:
        return r8;
    L8:
        r8 = 999999;
        goto L9
    }

    private static void l(Context r3) {
        String r4 = aw.a(r3, "hac_date", null);
        if (TextUtils.isEmpty(r4) == true) goto L12;
        SimpleDateFormat r5 = new SimpleDateFormat("yyyy-MM-dd");
        r5.setTimeZone(TimeZone.getTimeZone("GMT"));
        if (r4.equals(r5.format(new Date())) == false) goto L12;
        int r6 = aw.a(r3, "hac", -1);
        int r7 = aw.a(r3, "tac", -1);
        if (r6 == (-1)) goto L12;
        if (r7 == (-1)) goto L12;
        f58608a = r6;
    L10:
        f58609b = r7;
        return;
    L12:
        r7 = 0;
        f58608a = 0;
        goto L10
    }

    private static void m(Context r3) {
        SimpleDateFormat r4 = new SimpleDateFormat("yyyy-MM-dd");
        r4.setTimeZone(TimeZone.getTimeZone("GMT"));
        aw.b(r3, "hac_date", r4.format(new Date()));
        aw.b(r3, "hac", f58608a);
        aw.b(r3, "tac", f58609b);
    }

    private static String a(Context r3, int r4, String r5) {
        Configuration r6 = new Configuration(r3.getResources().getConfiguration());
        r6.setLocale(new Locale(r5));
        return r3.createConfigurationContext(r6).getResources().getString(r4);
    }

    public static void b(Context r3) {
        if (f58608a != (-1)) goto L5;
    L6:
        l(r3);     // Catch: Throwable -> L14
    L8:
        if (a(r3) == false) goto L10;
        f58608a++;     // Catch: Throwable -> L14
    L10:
        f58609b++;     // Catch: Throwable -> L14
        if (f58608a == 0) goto L17;
        m(r3);     // Catch: Throwable -> L14
        com.pgl.ssdk.ces.a.meta(160, null, new int[]{f58608a, f58609b});     // Catch: Throwable -> L14
        return;
    L17:
        return;
    L5:
        if (f58609b != (-1)) goto L8;
    }

    public static String c(Context r3) {
        String r4 = r3.getApplicationInfo().sourceDir;     // Catch: Throwable -> L4
    L5:
        if (r4 != null) goto L9;
        return "";
    L9:
        return r4.trim();
    L4:
        r4 = null;
        goto L5
    }

    public static String d(Context r3) {
        return a(r3, r3.getPackageManager().getApplicationInfo(r3.getPackageName(), 0).labelRes, "en");
    L4:
        return "";
    }

    private static boolean a(Context r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        List<ActivityManager.AppTask> r4 = ((ActivityManager) r3.getSystemService("activity")).getAppTasks();
        if (r4 != null) goto L8;
    L18:
        return false;
    L8:
        if (r4.isEmpty() == true) goto L18;
        Iterator<ActivityManager.AppTask> r5 = r4.iterator();
    L11:
        if (r5.hasNext() == false) goto L18;
        ActivityManager.AppTask r6 = r5.next();
        if (r6.getTaskInfo() == null) goto L11;
        if (a(com.example.common_player.floating.b.a(r6.getTaskInfo())) == false) goto L11;
        return true;
    }

    private static boolean a(Intent r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3.getFlags() & 8388608) == 0) goto L9;
        return true;
    L9:
        return false;
    }
}
