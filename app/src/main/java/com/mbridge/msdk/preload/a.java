package com.mbridge.msdk.preload;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    static {
    }

    public a() {
    }

    public void a(Map<String, Object> r3) {
    }

    public void b(Map<String, Object> r3) {
    }

    public void a(Map<String, Object> r6, int r7) {
        Object r3 = com.mbridge.msdk.mbnative.service.a.class.newInstance();     // Catch: Exception -> L4
        com.mbridge.msdk.mbnative.service.a.class.getMethod("preload", new Class[]{Map.class, Integer.TYPE}).invoke(r3, new Object[]{r6, Integer.valueOf(r7)});     // Catch: Exception -> L4
        return;
    }
}
