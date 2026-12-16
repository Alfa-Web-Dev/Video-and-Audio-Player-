package com.mbridge.msdk.tracker.network.toolbox;

import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.t;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static String a(String r3, t<?> r4) {
        if (TextUtils.isEmpty(r3) == true) goto L17;
        if (r4 == null) goto L21;
        byte[] r5 = r4.b();
        if (r5 != null) goto L9;
        return r3;
    L9:
        if (r5.length != 0) goto L12;
        return r3;
    L12:
        if (r3.endsWith("?") == false) goto L16;
        return r3 + new String(r5);
    L16:
        return r3 + "?" + new String(r5);
    L21:
        return "";
    L17:
        return "";
    }
}
