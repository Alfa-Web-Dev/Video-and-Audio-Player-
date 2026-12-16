package com.bytedance.sdk.component.utils;

import ads_mobile_sdk.im4;
import ads_mobile_sdk.jm4;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import androidx.media3.muxer.WebmConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private static HashMap<String, ArrayList<String>> qam;

    static {
        qam = new HashMap();
    }

    private static Signature[] nf(Context r3, String r4) {
        if (Build.VERSION.SDK_INT < 33) goto L8;
        PackageInfo r5 = jm4.a(r3.getPackageManager(), r4, im4.a(134217728));     // Catch: Exception -> L14
        if (androidx.core.content.pm.a.a(r5) != null) goto L7;
        return null;
    L7:
        return a.a(androidx.core.content.pm.a.a(r5));
    L8:
        PackageInfo r6 = r3.getPackageManager().getPackageInfo(r4, 64);     // Catch: Exception -> L14
        if (r6 != null) goto L11;
        return null;
    L11:
        return r6.signatures;
    L17:
        return null;
    }

    public static ArrayList<String> qam(Context r9, String r10) {
        ArrayList<String> r3 = null;
        if (r9 == null) goto L33;
        if (r10 == null) goto L33;
        String r4 = r9.getPackageName();
        if (r4 != null) goto L10;
        return null;
    L10:
        if (qam.get(r10) != null) goto L12;
        r3 = new ArrayList();
        Signature[] r11 = nf(r9, r4);     // Catch: Exception -> L21
        if (r11 == null) goto L32;
        int r5 = r11.length;     // Catch: Exception -> L21
        int r6 = 0;
    L17:
        if (r6 >= r5) goto L32;
        Signature r7 = r11[r6];     // Catch: Exception -> L21
        String r8 = "error!";
        if (SameMD5.TAG.equals(r10) == false) goto L24;
        r8 = qam(r7, SameMD5.TAG);     // Catch: Exception -> L21
    L29:
        r3.add(r8);     // Catch: Exception -> L21
        r6 = r6 + 1;
        goto L17
    L24:
        if ("SHA1".equals(r10) == false) goto L27;
        r8 = qam(r7, "SHA1");     // Catch: Exception -> L21
        goto L29
    L27:
        if ("SHA256".equals(r10) == false) goto L29;
        r8 = qam(r7, "SHA256");     // Catch: Exception -> L21
    L32:
        qam.put(r10, r3);
    L21:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "ev49pgq7Z86OTQ==", "XOs5pgq7Z+6OTNg=", 57);
        goto L32
    L12:
        return qam.get(r10);
    L33:
        return r3;
    }

    public static String qam(Context r3) {
        StringBuilder r4 = new StringBuilder();
        ArrayList<String> r5 = qam(r3, "SHA1");
        if (r5 == null) goto L14;
        if (r5.size() == 0) goto L14;
        int r6 = 0;
    L8:
        if (r6 >= r5.size()) goto L14;
        r4.append(r5.get(r6));
        if (r6 >= (r5.size() - 1)) goto L12;
        r4.append(",");
    L12:
        r6 = r6 + 1;
    L14:
        return r4.toString();
    }

    private static String qam(Signature r7, String r8) {
        byte[] r9 = r7.toByteArray();
        MessageDigest r10 = MessageDigest.getInstance(r8);     // Catch: Exception -> L9
        if (r10 == null) goto L13;
        byte[] r11 = r10.digest(r9);     // Catch: Exception -> L9
        StringBuilder r12 = new StringBuilder();     // Catch: Exception -> L9
        int r3 = r11.length;     // Catch: Exception -> L9
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L11;
        r12.append(Integer.toHexString((r11[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3).toUpperCase());     // Catch: Exception -> L9
        r12.append(":");     // Catch: Exception -> L9
        r4 = r4 + 1;     // Catch: Exception -> L9
        goto L7
    L11:
        return r12.substring(0, r12.length() - 1).toString();
    L13:
        return "error!";
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "ev49pgq7Z86OTQ==", "XOs5pgq7Z8aUX8VYrgi0LWj6P5wNuw==", WebmConstants.MkvEbmlElement.CHANNELS);
        return "error!";
    }
}
