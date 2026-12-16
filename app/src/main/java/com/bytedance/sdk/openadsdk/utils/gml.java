package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class gml {
    public static String qam() {
        String r3 = com.bytedance.sdk.openadsdk.bb.sh.qam.nf("tt_ver", "old", BuildConfig.VERSION_NAME);
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("tt_ver", "old", BuildConfig.VERSION_NAME);
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return BuildConfig.VERSION_NAME;
    L5:
        return r3;
    }
}
