package com.mbridge.msdk.mbnative.cache;

import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;

/* JADX INFO: loaded from: classes5.dex */
public abstract class b<K, V> {
    public b() {
    }

    public long a() {
        g r3 = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        if (r3 != null) goto L6;
        r3 = h.b().a();
    L6:
        return r3.b0() * 1000;
    }

    public abstract V a(K r3, int r4);

    public abstract void a(K r3, V r4);

    public abstract void a(K r3, V r4, String r5);

    public abstract void a(String r3, Campaign r4, String r5);

    public V b(K r3, int r4) {
        return null;
    }

    public long b() {
        g r3 = h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        if (r3 != null) goto L6;
        r3 = h.b().a();
    L6:
        return r3.c0() * 1000;
    }
}
