package com.bytedance.adsdk.ugeno.core;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private static Map<String, nf> qam;

    static {
        qam = new HashMap();
    }

    public static void qam(List<nf> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L18;
        Iterator<nf> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L19;
        nf r5 = r4.next();
        if (r5 == null) goto L8;
        qam.put(r5.qam(), r5);
        goto L8
    L19:
        return;
    }

    public static nf qam(String r3) {
        return qam.get(r3);
    }
}
