package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class bb {
    private static List<String> nf() {
        ArrayList r3 = new ArrayList();
        r3.add("android.permission.INTERNET");
        r3.add("android.permission.ACCESS_NETWORK_STATE");
        r3.add("android.permission.WAKE_LOCK");
        return r3;
    }

    public static void qam() {
        Context r3 = com.bytedance.sdk.openadsdk.core.xp.qam();
        if (r3 != null) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.component.utils.qi.lej() == false) goto L39;
        String r4 = r3.getPackageName();
        int r5 = r3.getApplicationInfo().targetSdkVersion;
        String[] r6 = r3.getPackageManager().getPackageInfo(r4, 4096).requestedPermissions;     // Catch: Throwable -> L26
        if (r6 != null) goto L12;
        return;
    L12:
        if (r6.length <= 0) goto L36;
        List<String> r7 = nf();     // Catch: Throwable -> L26
        int r8 = r6.length;     // Catch: Throwable -> L26
        int r9 = 0;
    L14:
        if (r9 >= r8) goto L20;
        String r10 = r6[r9];     // Catch: Throwable -> L26
        if (r10 == null) goto L18;
        r7.remove(r10);     // Catch: Throwable -> L26
    L18:
        r9 = r9 + 1;     // Catch: Throwable -> L26
        goto L14
    L20:
        if (r7.isEmpty() == true) goto L37;
        Iterator<String> r11 = r7.iterator();     // Catch: Throwable -> L26
    L22:
        if (r11.hasNext() == false) goto L40;
        String r12 = r11.next();     // Catch: Throwable -> L26
        goto L22
    L40:
        return;
    L37:
        return;
    L36:
        return;
    L26:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "cuAkgSC0bMSLT8U=", "WOYolgg=", 60);
        return;
    }
}
