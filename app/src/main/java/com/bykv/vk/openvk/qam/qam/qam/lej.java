package com.bykv.vk.openvk.qam.qam.qam;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.nf.qam.dvi;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class lej {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f25929a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f25930b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static dvi f25931c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f25932d = false;

    static {
    }

    public static dvi a() {
        if (f25931c != null) goto L6;
        dvi.qam r3 = new dvi.qam("v_config");
        TimeUnit r4 = TimeUnit.MILLISECONDS;
        f25931c = r3.qam(10000, r4).nf(10000, r4).lej(10000, r4).qam();
    L6:
        return f25931c;
    }

    public static String b() {
        if (TextUtils.isEmpty(f25930b) == false) goto L12;
        File r3 = new File(c().getFilesDir(), "ttad_dir");     // Catch: Throwable -> L9
        if (r3.exists() == true) goto L7;
        r3.mkdirs();     // Catch: Throwable -> L9
    L7:
        f25930b = r3.getAbsolutePath();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOUE7U=", "becpkAyfZsmGQ9A=", "XOs5owq4bMikT9FcmR20HlLqKJontXs=", 40);
    L12:
        return f25930b;
    }

    public static Context c() {
        return f25929a;
    }

    public static void d(Context r3, String r4) {
        f25929a = r3;
        f25930b = r4;
    }

    public static void e(dvi r3) {
        f25931c = r3;
    }

    public static boolean f() {
        return f25932d;
    }
}
