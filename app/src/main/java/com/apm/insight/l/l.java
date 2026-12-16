package com.apm.insight.l;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final CharSequence f24172a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CharSequence f24173b = null;

    static {
        f24172a = "amigo";
        f24173b = "funtouch";
    }

    public static String a() {
        String r3 = "";
        if (d.b() == false) goto L10;
        if (d.b() == true) goto L7;
        return "";
    L7:
        return "miui_" + a("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    L10:
        if (d.c() == false) goto L18;
        String r4 = Build.DISPLAY;
        if (r4 != null) goto L14;
    L16:
        return "";
    L14:
        if (r4.toLowerCase(Locale.getDefault()).contains("flyme") == false) goto L16;
        return r4;
    L18:
        if (b() == true) goto L20;
        String r5 = d.a();
        if (r5 != null) goto L27;
    L29:
        String r6 = "";
    L31:
        if (TextUtils.isEmpty(r6) == true) goto L33;
        return r6;
    L33:
        String r7 = a("ro.vivo.os.build.display.id");
        if (TextUtils.isEmpty(r7) == false) goto L36;
    L39:
        String r8 = Build.DISPLAY;
        if (TextUtils.isEmpty(r8) == false) goto L42;
    L45:
        String r9 = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(r9) == true) goto L54;
        String r10 = r9.toLowerCase(Locale.getDefault());
        if (r10.contains("360") == true) goto L52;
        if (r10.contains("qiku") == false) goto L54;
    L52:
        return a("ro.build.uiversion") + "_" + r8;
    L54:
        if (TextUtils.isEmpty(a("ro.letv.release.version")) == true) goto L57;
        r3 = "eui_" + a("ro.letv.release.version") + "_" + r8;
    L57:
        if (TextUtils.isEmpty(r3) == true) goto L59;
        return r3;
    L59:
        return r8;
    L42:
        if (r8.toLowerCase(Locale.getDefault()).contains(f24172a) == false) goto L45;
        return r8 + "_" + a("ro.gn.sv.version");
    L36:
        if (r7.toLowerCase(Locale.getDefault()).contains(f24173b) == false) goto L39;
        return a("ro.vivo.os.build.display.id") + "_" + a("ro.vivo.product.version");
    L27:
        if (r5.toLowerCase(Locale.getDefault()).contains("emotionui") == false) goto L29;
        r6 = r5 + "_" + Build.DISPLAY;
        goto L31
    L20:
        if (b() == true) goto L22;
        return "";
    L22:
        return "coloros_" + a("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }

    private static boolean b() {
        String r3 = Build.MANUFACTURER;
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        return r3.toLowerCase(Locale.getDefault()).contains("oppo");
    }

    private static String a(String r4) {
        String r3 = "";
        Process r5 = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(r4)));     // Catch: Throwable -> L7
        BufferedReader r6 = new BufferedReader(new InputStreamReader(r5.getInputStream()), 1024);     // Catch: Throwable -> L7
        r3 = r6.readLine();     // Catch: Throwable -> L10
        r5.destroy();     // Catch: Throwable -> L10
        com.apm.insight.a.a(r6);
        return r3;
    L8:
        com.apm.insight.a.a(r6);
        return r3;
    L7:
        r6 = null;
        goto L8
    }
}
