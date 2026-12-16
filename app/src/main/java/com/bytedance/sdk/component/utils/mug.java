package com.bytedance.sdk.component.utils;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class mug {
    public static boolean nf(List<?> r3) {
        if (qam(r3) == true) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean qam(List<?> r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.size() == 0) goto L10;
        return false;
    L10:
        return true;
    }
}
