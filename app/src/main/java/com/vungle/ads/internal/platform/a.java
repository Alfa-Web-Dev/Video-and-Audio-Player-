package com.vungle.ads.internal.platform;

import android.content.Context;
import android.telephony.TelephonyManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static String a(Context r3) {
        Intrinsics.h(r3, "context");
        Object r4 = r3.getSystemService("phone");
        String r5 = null;
        if ((r4 instanceof TelephonyManager) == false) goto L5;
        TelephonyManager r6 = (TelephonyManager) r4;
    L6:
        if (r6 == null) goto L8;
        r5 = r6.getNetworkOperatorName();
    L8:
        if (r5 != null) goto L11;
        return "";
    L11:
        return r5;
    L5:
        r6 = null;
        goto L6
    }
}
