package com.mbridge.msdk.foundation.same.report;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f53948a = "DomainReport";

    static {
    }

    public static boolean a(com.mbridge.msdk.setting.g r6, String r7) {
        if (r6 != null) goto L30;
    L29:
        return true;
    L30:
    L15:
        e = move-exception;
        q0.b(f53948a, e.getMessage());
        goto L29
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L29;
        int r3 = r6.L();     // Catch: Exception -> L15
        JSONArray r4 = r6.J();     // Catch: Exception -> L15
        JSONArray r8 = r6.I();     // Catch: Exception -> L15
        if (r8 == null) goto L18;
        int r5 = 0;
    L10:
        if (r5 >= r8.length()) goto L18;
        if (r7.contains(r8.getString(r5)) == true) goto L13;
        r5 = r5 + 1;     // Catch: Exception -> L15
        goto L10
    L13:
        return false;
    L18:
        if (r3 != 2) goto L29;
        if (r4 == null) goto L27;
        int r9 = 0;
    L21:
        if (r9 >= r4.length()) goto L27;
        if (r7.contains(r4.getString(r9)) == true) goto L25;
        r9 = r9 + 1;
        goto L21
    L25:
        return true;
    L27:
        return false;
    }
}
