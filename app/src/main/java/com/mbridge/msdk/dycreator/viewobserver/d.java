package com.mbridge.msdk.dycreator.viewobserver;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class d extends a {
    public d() {
    }

    public void a(Object r4) {
        monitor-enter(this);     // Catch: Exception -> L23
        ConcurrentHashMap<Integer, Object> r3 = this.f53347b;     // Catch: Throwable -> L17
        if (r3 != null) goto L6;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L17
        return;
    L6:
        if (r3.size() <= 0) goto L19;
        Iterator<Map.Entry<Integer, Object>> r5 = this.f53347b.entrySet().iterator();     // Catch: Throwable -> L17
    L9:
        if (r5.hasNext() == false) goto L19;
        Map.Entry<Integer, Object> r6 = r5.next();     // Catch: Throwable -> L17
        if (r6 == null) goto L9;
        if ((r6.getValue() instanceof i) == false) goto L9;
        i r7 = (i) r6.getValue();     // Catch: Throwable -> L17
        if (r7 == null) goto L9;
        r7.a(r4);     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;     // Catch: Exception -> L23
    L23:
        e = move-exception;
        e.printStackTrace();
    }
}
