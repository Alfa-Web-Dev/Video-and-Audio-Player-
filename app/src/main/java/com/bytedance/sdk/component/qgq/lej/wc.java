package com.bytedance.sdk.component.qgq.lej;

import android.text.TextUtils;
import com.tiktok.util.UrlConst;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    public static boolean qam(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        if (r3.startsWith("http://") == false) goto L7;
        return true;
    L7:
        if (r3.startsWith(UrlConst.HTTPS) == false) goto L13;
        return true;
    L13:
        return false;
    }
}
