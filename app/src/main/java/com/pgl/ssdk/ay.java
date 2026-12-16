package com.pgl.ssdk;

import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public class ay {
    public static void a(long r3) {
        Thread.currentThread();     // Catch: Throwable -> L4
        Thread.sleep(r3);     // Catch: Throwable -> L4
        return;
    }

    public static boolean a(long r3, long r4) {
        Calendar r5 = Calendar.getInstance();
        Calendar r6 = Calendar.getInstance();
        r5.setTimeInMillis(r3);
        r6.setTimeInMillis(r4);
        if (r5.get(1) == r6.get(1)) goto L5;
        return false;
    L5:
        if (r5.get(2) == r6.get(2)) goto L7;
        return false;
    L7:
        if (r5.get(6) != r6.get(6)) goto L12;
        return true;
    L12:
        return false;
    }
}
