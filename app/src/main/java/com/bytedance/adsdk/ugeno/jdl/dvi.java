package com.bytedance.adsdk.ugeno.jdl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class dvi {
    private static Map<String, qgq> qam;

    static {
        qam = new HashMap();
    }

    public static void qam(List<qgq> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.size() <= 0) goto L18;
        Iterator<qgq> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L19;
        qgq r5 = r4.next();
        if (r5 == null) goto L8;
        qam.put(r5.qam(), r5);
        goto L8
    L19:
        return;
    }

    public static qgq qam(String r3) {
        return qam.get(r3);
    }
}
