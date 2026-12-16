package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.tracker.network.t;

/* JADX INFO: loaded from: classes5.dex */
public class e implements com.mbridge.msdk.tracker.network.c {
    public e() {
    }

    @Override // com.mbridge.msdk.tracker.network.c
    public String a(t<?> r3) {
        String r4 = r3.t();
        int r5 = r3.g();
        if (r5 != 0) goto L6;
        return r4;
    L6:
        return Integer.toString(r5) + '-' + r4;
    }
}
