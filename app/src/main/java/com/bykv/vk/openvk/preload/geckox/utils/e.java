package com.bykv.vk.openvk.preload.geckox.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.bykv.vk.openvk.preload.geckox.logger.GeckoLogger;

/* JADX INFO: loaded from: classes2.dex */
public final class e {
    public static String a(Context r3) {
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService("connectivity");     // Catch: Throwable -> L31
        if (r4 != null) goto L6;
        return "unknow";
    L6:
        NetworkInfo r5 = r4.getActiveNetworkInfo();     // Catch: Throwable -> L31
        if (r5 != null) goto L9;
    L30:
        return "unknow";
    L9:
        if (r5.isAvailable() == false) goto L30;
        NetworkInfo r6 = r4.getNetworkInfo(1);     // Catch: Throwable -> L31
        if (r6 == null) goto L21;
        NetworkInfo.State r7 = r6.getState();     // Catch: Throwable -> L31
        if (r7 == null) goto L21;
        if (r7 != NetworkInfo.State.CONNECTED) goto L18;
        return "WIFI";
    L18:
        if (r7 != NetworkInfo.State.CONNECTING) goto L21;
        return "WIFI";
    L21:
        switch(((TelephonyManager) r3.getSystemService("phone")).getNetworkType()) {
            case 1: goto L28;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L26;
            case 7: goto L28;
            case 8: goto L26;
            case 9: goto L26;
            case 10: goto L26;
            case 11: goto L28;
            case 12: goto L26;
            case 13: goto L24;
            case 14: goto L26;
            case 15: goto L26;
            default: goto L23;
        };
    L23:
        return "unknow";
    L24:
        return "4G";
    L26:
        return "3G";
    L28:
        return "2G";
    L31:
        th = move-exception;
        GeckoLogger.w("gecko-debug-tag", "getNetworkState:", th);
        return "null";
    }
}
