package com.pgl.ssdk;

import android.os.Handler;

/* JADX INFO: loaded from: classes5.dex */
public class ar {
    private static Handler a() {
        return az.a().b();
    }

    public static Handler b() {
        return az.a().c();
    }

    public static void a(Runnable r3) {
        if (r3 == null) goto L7;
        Handler r4 = a();
        if (r4 == null) goto L8;
        r4.post(r3);
        return;
    L8:
        return;
    }

    public static void b(Runnable r3) {
        a(r3, 0);
    }

    public static void a(Runnable r3, long r4) {
        if (r3 == null) goto L7;
        Handler r5 = b();
        if (r5 == null) goto L8;
        r5.postDelayed(r3, r4);
        return;
    L8:
        return;
    }
}
