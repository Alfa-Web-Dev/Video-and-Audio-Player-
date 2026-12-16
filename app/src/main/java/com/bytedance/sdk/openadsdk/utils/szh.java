package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class szh {
    public static String qam(Context r3) {
        int r4 = com.bytedance.sdk.component.utils.szh.qam(r3, 0);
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
}
