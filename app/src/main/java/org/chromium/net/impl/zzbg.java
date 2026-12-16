package org.chromium.net.impl;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzbg {
    public static long a(Map r5) {
        long r3 = 0;
        if (r5 != null) goto L5;
        return 0;
    L5:
        Iterator r6 = r5.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L18;
        Map.Entry r4 = (Map.Entry) r6.next();
        String r7 = (String) r4.getKey();
        if (r7 == null) goto L12;
        r3 = r3 + ((long) r7.length());
    L12:
        if (r4.getValue() == null) goto L7;
        Iterator r8 = ((List) r4.getValue()).iterator();
    L16:
        if (r8.hasNext() == false) goto L7;
        r3 = r3 + ((long) ((String) r8.next()).length());
        goto L16
    L18:
        return r3;
    }

    public static CronetLogger.CronetTrafficInfo.RequestTerminalState b(int r3) {
        if (r3 == 0) goto L10;
        if (r3 == 1) goto L8;
        return CronetLogger.CronetTrafficInfo.RequestTerminalState.f97854c;
    L8:
        return CronetLogger.CronetTrafficInfo.RequestTerminalState.f97853b;
    L10:
        return CronetLogger.CronetTrafficInfo.RequestTerminalState.f97852a;
    }
}
