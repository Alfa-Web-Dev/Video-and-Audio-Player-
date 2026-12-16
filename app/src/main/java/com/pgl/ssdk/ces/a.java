package com.pgl.ssdk.ces;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public final class a {
    public a() {
    }

    public static native Object meta(int r3, Context r4, Object r5);

    public static Object njss(int r3, Object r4) {
        c r5 = c.e();     // Catch: Throwable -> L8
        if (r5 == null) goto L7;
        return r5.a(r3, r4);
    L7:
        return null;
    }
}
