package com.mbridge.msdk.dycreator.viewobserver;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class h extends a {
    public h() {
    }

    public void a(Object r4) {
        ConcurrentHashMap<Integer, Object> r3 = this.f53347b;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.size() <= 0) goto L31;
        Iterator<Map.Entry<Integer, Object>> r5 = this.f53347b.entrySet().iterator();
    L8:
        if (r5.hasNext() == false) goto L32;
        Map.Entry<Integer, Object> r6 = r5.next();
        if (r6 == null) goto L8;
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L8
    L12:
        if (r6.getValue() == null) goto L8;
        g r7 = (g) r6.getValue();     // Catch: Exception -> L17
        if (r7 == null) goto L8;
        r7.a(r4);     // Catch: Exception -> L17
        goto L8
    L32:
        return;
    }
}
