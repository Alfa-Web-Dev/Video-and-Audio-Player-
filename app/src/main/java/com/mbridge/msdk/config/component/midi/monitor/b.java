package com.mbridge.msdk.config.component.midi.monitor;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    public b() {
    }

    public void a(String r3, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4) {
        new com.mbridge.msdk.config.component.common.kit.a().a(r3, r4);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L11;
        q0.b("OMSDKPlayerMonitor", e.getMessage(), e);
        return;
    }
}
