package com.bytedance.sdk.openadsdk.gow.nf;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.ouv;

/* JADX INFO: loaded from: classes3.dex */
public class wc {
    public static boolean qam(View r3, int r4) {
        return qam(r3, false, r4);
    }

    public static boolean qam(View r3, boolean r4, int r5) {
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r4 == false) goto L7;
        int r6 = 30;
    L9:
        return ouv.qam(r3, r6, r5, false);
    L7:
        r6 = 50;
        goto L9
    }
}
