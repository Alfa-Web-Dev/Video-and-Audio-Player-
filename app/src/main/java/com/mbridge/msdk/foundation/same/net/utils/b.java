package com.mbridge.msdk.foundation.same.net.utils;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.c1;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53881a = "b";

    static {
    }

    public static void a(e r3, String r4, String r5) {
        if (r3 == null) goto L15;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (a1.a(r4) == false) goto L6;
        return;
    L6:
        if (a1.a(r5) == true) goto L17;
        r3.a(r4, r5);     // Catch: Exception -> L10
        return;
    L17:
        return;
    }

    public static void a(String r3) {
    L10:
        th = move-exception;
        q0.b(f53881a, th.getMessage());
        return;
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (r3.startsWith("http") == false) goto L8;
        r3 = c1.a(r3);     // Catch: Throwable -> L10
    L8:
        TextUtils.isEmpty(r3);     // Catch: Throwable -> L10
    }
}
