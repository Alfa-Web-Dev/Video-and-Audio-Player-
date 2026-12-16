package com.bytedance.sdk.openadsdk.core.oe;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.settings.dvi;
import com.tiktok.util.UrlConst;

/* JADX INFO: loaded from: classes3.dex */
public class jdl {
    public static String qam(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return r3;
    L6:
        return qam(dvi.nf().bb(), r3);
    }

    public static String qam(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return r4;
    L6:
        if (r4.startsWith("http://") == false) goto L8;
    L18:
        return r4;
    L8:
        if (r4.startsWith(UrlConst.HTTPS) == true) goto L18;
        if (TextUtils.isEmpty(r3) == true) goto L17;
        if (r3.endsWith("/") == true) goto L17;
        return r3 + "/static/" + r4;
    L17:
        return r3 + "static/" + r4;
    }
}
