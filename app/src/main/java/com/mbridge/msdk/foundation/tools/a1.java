package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes5.dex */
public class a1 {
    public static boolean a(String r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (TextUtils.isEmpty(r3.trim()) == false) goto L6;
        return true;
    L6:
        if ("null".equals(r3) == true) goto L13;
        return false;
    L13:
        return true;
    }

    public static boolean b(String r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (TextUtils.isEmpty(r3.trim()) == false) goto L6;
        return false;
    L6:
        if ("null".equals(r3) == true) goto L13;
        return true;
    L13:
        return false;
    }
}
