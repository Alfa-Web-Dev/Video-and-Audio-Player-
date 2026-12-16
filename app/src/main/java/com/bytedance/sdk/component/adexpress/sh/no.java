package com.bytedance.sdk.component.adexpress.sh;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.ev;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class no {
    public static float lej(Context r3, float r4) {
        if (r3 != null) goto L5;
        r3 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().nf();
    L5:
        return r4 * sh(r3);
    }

    public static int nf(Context r3, float r4) {
        if (r3 != null) goto L4;
        r3 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().nf();
    L4:
        float r5 = sh(r3);
        if (r5 > 0.0f) goto L8;
        r5 = 1.0f;
    L8:
        return (int) ((r4 / r5) + 0.5f);
    }

    public static int qam(float r3, float r4, float r5, float r6) {
        return (((((int) ((r3 * 255.0f) + 0.5f)) << 24) | (((int) ((r4 * 255.0f) + 0.5f)) << 16)) | (((int) ((r5 * 255.0f) + 0.5f)) << 8)) | ((int) ((r6 * 255.0f) + 0.5f));
    }

    private static float sh(Context r3) {
        return r3.getResources().getDisplayMetrics().density;
    }

    public static float qam(Context r3, float r4) {
        if (r3 != null) goto L5;
        r3 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().nf();
    L5:
        return (r4 * sh(r3)) + 0.5f;
    }

    public static String lej(@NonNull Context r5) {
        String r3 = "";
        Locale r6 = ev.nf(r5).getConfiguration().getLocales().get(0);     // Catch: Throwable -> L7
        r3 = r6.getLanguage();     // Catch: Throwable -> L7
        if (r6.getCountry().equals("TW") == false) goto L10;
        r3 = "zhHant";
    L10:
        return qam(r3);
    L7:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJ804lGxA==", "aO0/kAayXNOJRsQ=", "XOs5uQKybtKBTdI=", Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        goto L10
    }

    public static int nf(Context r3) {
        if (r3 != null) goto L4;
        r3 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().nf();
    L4:
        Display r4 = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r5 = new DisplayMetrics();
        r4.getRealMetrics(r5);
        return r5.heightPixels;
    }

    public static int qam(Context r3) {
        if (r3 != null) goto L5;
        r3 = com.bytedance.sdk.component.adexpress.qam.qam.qam.qam().lej().nf();
    L5:
        return r3.getResources().getDisplayMetrics().widthPixels;
    }

    private static String qam(String r3) {
        r3.getClass();
        byte r4 = -1;
        switch(r3.hashCode()) {
            case 3121: goto L22;
            case 3383: goto L18;
            case 3428: goto L14;
            case 3494: goto L10;
            case 3886: goto L6;
            default: goto L25;
        };
    L25:
        switch(r4) {
            case 0: goto L35;
            case 1: goto L33;
            case 2: goto L31;
            case 3: goto L29;
            case 4: goto L27;
            default: goto L26;
        };
    L26:
        return r3;
    L27:
        return "cn";
    L29:
        return "my";
    L31:
        return "korea";
    L33:
        return "japan";
    L35:
        return "aa";
    L6:
        if (r3.equals("zh") == false) goto L25;
        r4 = 4;
        goto L25
    L10:
        if (r3.equals("ms") == false) goto L25;
        r4 = 3;
        goto L25
    L14:
        if (r3.equals("ko") == false) goto L25;
        r4 = 2;
        goto L25
    L18:
        if (r3.equals("ja") == false) goto L25;
        r4 = 1;
        goto L25
    L22:
        if (r3.equals("ar") == false) goto L25;
        r4 = 0;
        goto L25
    }
}
