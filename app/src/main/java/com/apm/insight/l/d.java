package com.apm.insight.l;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f24147a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f24148b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f24149c = null;

    static {
        f24149c = Pattern.compile("^0-([\\d]+)$");
    }

    public static boolean a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r3 = b("ro.build.version.emui");
    L6:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        if (r3.toLowerCase(Locale.getDefault()).startsWith("emotionui") == false) goto L12;
        return true;
    L12:
        return e();
    }

    private static String b(String r3) {
        String r4 = null;
        BufferedReader r5 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(String.valueOf(r3))).getInputStream()), 1024);     // Catch: Throwable -> L7
        r4 = r5.readLine();     // Catch: Throwable -> L10
        r5.close();     // Catch: Throwable -> L10
        com.apm.insight.a.a(r5);
        return r4;
    L8:
        com.apm.insight.a.a(r5);
        return r4;
    L7:
        r5 = null;
        goto L8
    }

    public static boolean c() {
        if (Build.DISPLAY.contains("Flyme") == false) goto L5;
        return true;
    L5:
        if (Build.USER.equals("flyme") == true) goto L11;
        return false;
    L11:
        return true;
    }

    public static int d() {
        int r3 = f24148b;
        if (r3 <= 0) goto L5;
        return r3;
    L5:
        int r4 = c("/sys/devices/system/cpu/possible");
        if (r4 > 0) goto L8;
        r4 = c("/sys/devices/system/cpu/present");
    L8:
        if (r4 > 0) goto L10;
        r4 = e("/sys/devices/system/cpu/");
    L10:
        if (r4 > 0) goto L12;
        r4 = Runtime.getRuntime().availableProcessors();
    L12:
        if (r4 > 0) goto L14;
        r4 = 1;
    L14:
        f24148b = r4;
        return r4;
    }

    private static boolean e() {
        String r3 = Build.BRAND;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r3) == false) goto L7;
    L8:
        String r4 = Build.MANUFACTURER;     // Catch: Throwable -> L14
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (r4.toLowerCase(Locale.getDefault()).startsWith("huawei") == false) goto L18;
    L12:
        return true;
    L18:
        return false;
    L17:
        return false;
    L7:
        if (r3.toLowerCase(Locale.getDefault()).startsWith("huawei") == true) goto L12;
    L19:
        return false;
    }

    private static int c(String r3) {
        BufferedReader r4 = new BufferedReader(new InputStreamReader(new FileInputStream(r3)));     // Catch: Throwable -> L10
        String r5 = r4.readLine();     // Catch: Throwable -> L17
        if (r5 == null) goto L22;
        int r6 = d(r5);     // Catch: Throwable -> L17
        r4.close();     // Catch: IOException -> L15
    L7:
        return r6;
    L22:
        r4.close();     // Catch: IOException -> L16
        return -1;
    L27:
        return -1;
    L11:
        if (r4 != null) goto L22;
        return -1;
    L10:
        r4 = null;
        goto L11
    }

    private static int e(String r3) {
        File[] r4 = new File(r3).listFiles(new AnonymousClass1());     // Catch: Throwable -> L10
        if (r4 != null) goto L5;
        return -1;
    L5:
        if (r4.length <= 0) goto L13;
        return r4.length;
    L13:
        return -1;
    L14:
        return -1;
    }

    public static String a() {
        return b("ro.build.version.emui");
    }

    public static boolean b() {
        if (f24147a == true) goto L9;
        Class.forName("miui.os.Build");     // Catch: Exception -> L7
        com.apm.insight.k.e.f24101a = true;     // Catch: Exception -> L7
        f24147a = true;     // Catch: Exception -> L7
        return true;
    L7:
        f24147a = true;
    L9:
        return com.apm.insight.k.e.f24101a;
    }

    private static int d(String r3) {
        Matcher r4 = f24149c.matcher(r3);
        if (r4.matches() == true) goto L11;
        return -1;
    L11:
        return Integer.parseInt(r4.group(1)) + 1;
    L13:
        return -1;
    }
}
