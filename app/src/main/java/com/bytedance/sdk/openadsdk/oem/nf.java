package com.bytedance.sdk.openadsdk.oem;

import org.chromium.net.NetError;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    public static int nf(int r3) {
        if (r3 != 8) goto L5;
        return -3;
    L5:
        if (r3 != 10) goto L7;
        return -100;
    L7:
        if (r3 == 11) goto L10;
        return 0;
    L10:
        return NetError.ERR_CONNECTION_RESET;
    }

    public static int qam(int r3) {
        if (r3 != 2) goto L5;
        return 7;
    L5:
        if (r3 != 3) goto L7;
        return 1;
    L7:
        if (r3 != 4) goto L9;
        return 2;
    L9:
        if (r3 != 5) goto L11;
        return 3;
    L11:
        if (r3 == 6) goto L14;
        return 0;
    L14:
        return 4;
    }
}
