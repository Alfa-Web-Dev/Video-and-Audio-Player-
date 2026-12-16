package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class f implements com.mbridge.msdk.video.module.listener.a {
    public f() {
    }

    @Override // com.mbridge.msdk.video.module.listener.a
    public void a(int r3, Object r4) {
        q0.b("NotifyListener", "onNotify,type=" + r3 + ",pt=" + r4);
    }
}
