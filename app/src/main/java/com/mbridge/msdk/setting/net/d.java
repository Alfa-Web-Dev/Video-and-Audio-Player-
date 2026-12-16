package com.mbridge.msdk.setting.net;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.net.wrapper.e;
import com.mbridge.msdk.foundation.tools.g;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class d {
    public static void a(Context r3, e r4) {
        if (r4 == null) goto L14;
        r4.a("gaid", g.d());     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L13;
        q0.b("SettingRequestDiff", e.getMessage());
        return;
    L13:
        return;
    }
}
