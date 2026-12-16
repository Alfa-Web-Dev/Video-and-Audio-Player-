package com.bytedance.sdk.component.adexpress.sh;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    public static boolean qam(String r3) {
        if (com.bytedance.sdk.component.adexpress.sh.nf() == true) goto L5;
        return false;
    L5:
        if (TextUtils.equals(r3, "embeded_ad") == false) goto L7;
        return true;
    L7:
        if (TextUtils.equals(r3, "banner_ad") == false) goto L13;
        return true;
    L13:
        return false;
    }
}
