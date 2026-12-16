package com.bytedance.adsdk.ugeno.no;

import androidx.work.WorkInfo;
import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static int qam(boolean r3, int r4, int r5) {
        if (r5 == 0) goto L12;
        if (r3 == false) goto L12;
        int r6 = r4 + WorkInfo.STOP_REASON_UNKNOWN;
        int r7 = Math.abs(r6) % r5;
        if (r6 >= 0) goto L11;
        if (r7 == 0) goto L11;
        return r5 - r7;
    L11:
        return r7;
    L12:
        return r4;
    }

    public static boolean qam(int r3, Collection<?> r4) {
        if (r3 >= 0) goto L4;
        return false;
    L4:
        if (r3 >= r4.size()) goto L9;
        return true;
    L9:
        return false;
    }
}
