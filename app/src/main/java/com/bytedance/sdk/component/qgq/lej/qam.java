package com.bytedance.sdk.component.qgq.lej;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    public static boolean qam(Map<String, String> r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        String r4 = "content-type";
        if (TextUtils.isEmpty(r3.get("content-type")) == false) goto L10;
        r4 = "Content-Type";
        if (TextUtils.isEmpty(r3.get("Content-Type")) == false) goto L10;
        String r5 = "";
    L12:
        if (r5.contains("application/octet-stream") == false) goto L15;
        return true;
    L15:
        return false;
    L10:
        r5 = r3.get(r4);
        goto L12
    }
}
