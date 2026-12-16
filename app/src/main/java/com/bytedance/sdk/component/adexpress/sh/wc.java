package com.bytedance.sdk.component.adexpress.sh;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    public static boolean nf(String r3) {
        if (com.bytedance.sdk.component.adexpress.sh.nf() == true) goto L5;
        return false;
    L5:
        if (qam(r3) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean qam(String r3) {
        if (TextUtils.equals(r3, "fullscreen_interstitial_ad") == false) goto L5;
        return true;
    L5:
        if (TextUtils.equals(r3, "rewarded_video") == true) goto L11;
        return false;
    L11:
        return true;
    }
}
