package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.tiktok.util.UrlConst;

/* JADX INFO: loaded from: classes2.dex */
public class qz {
    public static boolean jdl(Context r3) {
        if (lej(r3) != 5) goto L6;
        return true;
    L6:
        return false;
    }

    public static int lej(Context r3) {
        return szh.qam(r3, 60000);
    }

    public static int nf(Context r3) {
        int r4 = lej(r3);
        if (r4 != 1) goto L5;
        return 0;
    L5:
        if (r4 != 4) goto L7;
        return 1;
    L7:
        if (r4 != 5) goto L9;
        return 4;
    L9:
        if (r4 == 6) goto L11;
        return r4;
    L11:
        return 6;
    }

    public static String no(Context r3) {
        int r4 = lej(r3);
        if (r4 != 2) goto L5;
        return "2g";
    L5:
        if (r4 != 3) goto L7;
        return "3g";
    L7:
        if (r4 != 4) goto L9;
        return "wifi";
    L9:
        if (r4 != 5) goto L11;
        return "4g";
    L11:
        if (r4 == 6) goto L14;
        return "mobile";
    L14:
        return "5g";
    }

    public static boolean qam(Context r3) {
        if (lej(r3) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean qgq(Context r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        int r4 = lej(r3);
        if (r4 != 2) goto L8;
        return true;
    L8:
        if (r4 != 3) goto L10;
        return true;
    L10:
        if (r4 != 4) goto L12;
        return true;
    L12:
        if (r4 != 5) goto L14;
        return true;
    L14:
        if (r4 == 6) goto L21;
        return false;
    L21:
        return true;
    }

    public static boolean sh(Context r3) {
        if (lej(r3) != 4) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean wc(Context r3) {
        if (lej(r3) != 6) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean qam(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (r3.startsWith("http://") == false) goto L7;
        return true;
    L7:
        if (r3.startsWith(UrlConst.HTTPS) == false) goto L13;
        return true;
    L13:
        return false;
    }
}
