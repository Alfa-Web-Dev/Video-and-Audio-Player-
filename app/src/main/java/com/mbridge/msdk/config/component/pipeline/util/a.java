package com.mbridge.msdk.config.component.pipeline.util;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static long a(String r4) {
    L13:
        q0.b("PipelineUtil", "Pipeline convert delay time error, will use 0");
        return 0;
    L4:
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return 0;
    L7:
        if (r4.contains(".") == false) goto L12;
        return Math.round(Float.parseFloat(r4) * 1000.0f);
    L12:
        return ((long) Integer.parseInt(r4)) * 1000;
    }

    public static String a() {
        Package r3 = com.mbridge.msdk.config.component.pipeline.a.class.getPackage();
        if (r3 == null) goto L11;
        String r4 = r3.getName();
        if (TextUtils.isEmpty(r4) == true) goto L13;
        int r5 = r4.lastIndexOf(".");
        if (r5 == 0) goto L14;
        String r6 = r4.substring(0, r5);
        if (TextUtils.isEmpty(r6) == true) goto L15;
        return r6;
    L15:
        return "com.mbridge.msdk.config.component";
    L14:
        return "com.mbridge.msdk.config.component";
    L13:
        return "com.mbridge.msdk.config.component";
    L11:
        return "com.mbridge.msdk.config.component";
    }
}
