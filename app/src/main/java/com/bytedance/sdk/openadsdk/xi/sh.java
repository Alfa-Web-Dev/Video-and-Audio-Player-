package com.bytedance.sdk.openadsdk.xi;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.fa;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class sh extends qam {
    public static lej qam;

    static {
    }

    public static String qam(com.bytedance.sdk.component.qgq.nf.lej r4, String r5) {
        if (fa.lej() == false) goto L10;
        lej r3 = nf.qam("net");
        if (r3 == null) goto L10;
        Map r6 = (Map) r3.qam(1, new Object[]{r5});
        if (r6 == null) goto L10;
        String r7 = (String) r6.get("url");
        if (TextUtils.isEmpty(r7) == true) goto L14;
        r5 = r7;
    L14:
        Map r8 = (Map) r6.get("header");
        if (r8 == null) goto L20;
        Iterator r9 = r8.keySet().iterator();
    L18:
        if (r9.hasNext() == false) goto L20;
        String r10 = (String) r9.next();
        r4.nf(r10, (String) r8.get(r10));
    L20:
        return r5;
    L10:
        return r5;
    }
}
