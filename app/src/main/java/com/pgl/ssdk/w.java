package com.pgl.ssdk;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: loaded from: classes5.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f58761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f58762b;

    static {
    }

    public static String a() {
        if (TextUtils.isEmpty(f58762b) == false) goto L6;
        f58762b = b();
    L6:
        return f58762b;
    }

    private static String b() {
        if (a("com.samsung.android.knox.SemPersonaManager") == false) goto L5;
        return "samsung";
    L5:
        if (a("com.samsung.android.knoxguard.KnoxGuardManager") == false) goto L7;
        return "samsung";
    L7:
        if (a("androidhnext.Manifest") == false) goto L9;
        return "honor";
    L9:
        if (a("androidhnext.R") == false) goto L11;
        return "honor";
    L11:
        if (a("androidhwext.Manifest") == false) goto L13;
        return "huawei";
    L13:
        if (a("androidhwext.R") == false) goto L15;
        return "huawei";
    L15:
        if (a("oppo.Manifest") == false) goto L17;
        return "oppo";
    L17:
        if (a("oppo.R") == false) goto L19;
        return "oppo";
    L19:
        if (a("oplus.Manifest") == false) goto L21;
        return "oppo";
    L21:
        if (a("oplus.R") == false) goto L23;
        return "oppo";
    L23:
        if (a("com.oneplus.Manifest") == false) goto L25;
        return "oppo";
    L25:
        if (a("com.oneplus.R") == false) goto L27;
        return "oppo";
    L27:
        if (a("vivo.Manifest") == false) goto L29;
        return "vivo";
    L29:
        if (a("vivo.R") == false) goto L31;
        return "vivo";
    L31:
        if (a("miui.Manifest") == false) goto L33;
        return "xiaomi";
    L33:
        if (a("miui.R") == false) goto L35;
        return "xiaomi";
    L35:
        if (a("miui.os.Build") == false) goto L37;
        return "xiaomi";
    L37:
        if (a("lineageos.platform.Manifest") == false) goto L39;
        return "lineage";
    L39:
        if (a("lineageos.platform.R") == false) goto L41;
        return "lineage";
    L41:
        if (b("/system/framework/com.motorola.motosignature.jar") == false) goto L45;
        return "moto";
    L45:
        if (b("/system/framework/transsion-framework.jar") == false) goto L47;
        return "transsion";
    L47:
        if (b("/system/framework/transsion-services.jar") == true) goto L66;
        return "other";
    L66:
        return "transsion";
    }

    public static String a(Context r3) {
        String r4 = f58761a;
        if (r4 == null) goto L5;
        return r4;
    L5:
        String r5 = Settings.Global.getString(r3.getContentResolver(), "boot_count");
        f58761a = r5;
        return r5;
    }

    private static boolean b(String r3) {
        return new File(r3).exists();
    L4:
        return false;
    }

    private static boolean a(String r3) {
        Class.forName(r3);     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }
}
