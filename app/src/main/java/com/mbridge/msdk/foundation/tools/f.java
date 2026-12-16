package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static boolean a(Context r4) {
        if (r4 != null) goto L13;
        return false;
    L13:
        Resources r5 = r4.getResources();     // Catch: Throwable -> L10
        if (r5.getDimensionPixelSize(r5.getIdentifier("navigation_bar_height", "dimen", "android")) <= 0) goto L9;
        return true;
    L9:
        return false;
    L10:
        th = move-exception;
        q0.b("DomainSameTool", th.getMessage(), th);
        return false;
    }
}
