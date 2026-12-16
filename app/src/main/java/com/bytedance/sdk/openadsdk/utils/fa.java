package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class fa {
    private static String qam;

    public static boolean lej() {
        return false;
    }

    public static String nf() {
        if (TextUtils.isEmpty(qam) == false) goto L6;
        qam = new String(Base64.decode("ZGV2aWNlX2lk", 0));
    L6:
        return qam;
    }

    public static boolean qam() {
        if (com.bytedance.sdk.component.utils.qi.lej() == true) goto L6;
        return false;
    L6:
        if (com.bytedance.sdk.openadsdk.core.nih.nf().xp() == true) goto L8;
    L11:
        return false;
    L8:
        if (com.bytedance.sdk.openadsdk.core.nih.nf().bb() == false) goto L11;
        return true;
    }

    public static String qam(String r5) {
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+s+gSu5ZdeFWOJJhR2z", "Wv49kA24SMmZbthSniWhL3TgGIcP", 83);
        return r5;
    L3:
        if (qam() == false) goto L7;
        String r3 = com.bytedance.sdk.openadsdk.core.nih.nf().vpf();     // Catch: Throwable -> L10
        if (TextUtils.isEmpty(r3) == true) goto L7;
        Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(r3)));     // Catch: Throwable -> L10
        return Uri.parse(r5).buildUpon().appendQueryParameter(nf(), r3).appendQueryParameter("aid", "5001121").toString();
    L7:
        return r5;
    }
}
