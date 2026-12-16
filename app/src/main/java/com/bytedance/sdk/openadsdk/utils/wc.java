package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class wc {
    public static String qam(String r4) {
        if (com.bytedance.sdk.component.utils.qi.lej() == true) goto L6;
    L7:
        return r4;
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L7;
        com.bytedance.sdk.openadsdk.core.model.nih r3 = new com.bytedance.sdk.openadsdk.core.model.nih(com.bytedance.sdk.openadsdk.core.nih.nf().cd());
        StringBuilder r5 = new StringBuilder(r4);
        Iterator<String> r6 = r3.nf().iterator();
    L10:
        if (r6.hasNext() == false) goto L18;
        String r7 = r6.next();
        if (r5.toString().contains(r7) == false) goto L10;
        if (r5.toString().contains("?") == true) goto L15;
        r5.append("?");
        r5.append(r3.qam());
        goto L10
    L15:
        r5.append("&");
        r5.append(r3.qam());
        goto L10
    L18:
        return r5.toString();
    }
}
