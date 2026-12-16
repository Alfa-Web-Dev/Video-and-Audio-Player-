package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes5.dex */
public class i0 {
    public static boolean a(int r3) {
        if (r3 != (-1)) goto L5;
        return false;
    L5:
        if (((-16777216) & r3) != 0) goto L7;
        return false;
    L7:
        if ((r3 & 16711680) == 0) goto L13;
        return true;
    L13:
        return false;
    }

    public static int a(Context r5, String r6, String r7) {
        String r3 = "";
        r3 = com.mbridge.msdk.foundation.controller.c.n().i();     // Catch: Exception -> L6
    L8:
        if (a1.a(r3) == false) goto L12;
        if (r5 == null) goto L12;
        r3 = r5.getPackageName();     // Catch: Exception -> L18
    L12:
        if (a1.a(r3) == false) goto L14;
        return -1;
    L14:
        if (r5 == null) goto L17;
        return r5.getResources().getIdentifier(r6, r7, r3);
    L17:
        return -1;
    L6:
        q0.b("ResourceUtil", "MBSDKContext.getInstance() is null resName:" + r6);     // Catch: Exception -> L18
    L18:
        q0.b("ResourceUtil", "Resource not found resName:" + r6);
        return -1;
    }

    public static Resources a(Context r3) {
        if (r3 != null) goto L9;
    L8:
        return null;
    L9:
        return r3.getResources();
    L6:
        e = move-exception;
        q0.b("ResourceUtil", "Resource error:" + e.getMessage());
        goto L8
    }
}
