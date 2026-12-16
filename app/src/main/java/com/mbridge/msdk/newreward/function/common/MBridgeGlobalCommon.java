package com.mbridge.msdk.newreward.function.common;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.y0;
import com.mbridge.msdk.video.bt.module.orglistener.h;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MBridgeGlobalCommon {
    public static String SESSION_ID = "";
    public static Map<String, h> showRewardListenerMap;

    static {
        showRewardListenerMap = new HashMap();
    }

    public MBridgeGlobalCommon() {
    }

    public static void setAlertDialogText(String r3, String r4, String r5, String r6, String r7) {
        Context r8 = c.n().d();
        if (TextUtils.isEmpty(r4) == true) goto L6;
        y0.b(r8, "MBridge_ConfirmTitle" + r3, r4.trim());
    L6:
        if (TextUtils.isEmpty(r5) == true) goto L9;
        y0.b(r8, "MBridge_ConfirmContent" + r3, r5.trim());
    L9:
        if (TextUtils.isEmpty(r7) == true) goto L12;
        y0.b(r8, "MBridge_CancelText" + r3, r7.trim());
    L12:
        if (TextUtils.isEmpty(r6) == true) goto L15;
        y0.b(r8, "MBridge_ConfirmText" + r3, r6.trim());
        return;
    }
}
