package com.bytedance.sdk.component.adexpress.sh;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    public static boolean qam(Context r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (TextUtils.getLayoutDirectionFromLocale(r3.getResources().getConfiguration().locale) == 1) goto L8;
    L10:
        return false;
    L8:
        if ((r3.getApplicationInfo().flags & 4194304) != 4194304) goto L10;
        return true;
    }
}
