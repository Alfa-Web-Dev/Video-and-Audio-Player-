package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static Long a(File r8) {
        File[] r9 = r8.listFiles(new AnonymousClass1());
        Long r3 = null;
        if (r9 != null) goto L5;
    L17:
        return r3;
    L5:
        if (r9.length == 0) goto L17;
        int r4 = r9.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L17;
        Long r6 = Long.valueOf(r9[r5].getName());     // Catch: Exception -> L18
        long r7 = r6.longValue();     // Catch: Exception -> L18
        if (r3 != null) goto L14;
    L12:
        r3 = r6;
        goto L16
    L14:
        if (r7 > r3.longValue()) goto L12;
    L16:
        r5 = r5 + 1;
        goto L8
    }

    public static List<Long> b(File r4) {
        File[] r5 = r4.listFiles(new AnonymousClass2());
        if (r5 != null) goto L5;
        return null;
    L5:
        if (r5.length == 0) goto L20;
        ArrayList r3 = new ArrayList();
        int r6 = r5.length;
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L12;
        Long r8 = Long.valueOf(r5[r7].getName());     // Catch: Exception -> L15
        r8.longValue();     // Catch: Exception -> L15
        r3.add(r8);     // Catch: Exception -> L15
    L11:
        r7 = r7 + 1;
        goto L8
    L12:
        return r3;
    L20:
        return null;
    }
}
