package com.bykv.vk.openvk.qam.qam.nf.sh;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class qam {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f25928a = 0;

    static {
        f25928a = Build.VERSION.SDK_INT;
    }

    public static int a(long r4, long r6) {
        if (r6 <= 0) goto L5;
        int r5 = (int) (((r4 * 1.0d) / r6) * 100.0d);
    L7:
        return Math.min(Math.max(0, r5), 100);
    L5:
        r5 = 0;
        goto L7
    }

    public static String b(long r9) {
        StringBuilder r3 = new StringBuilder();
        long r4 = r9 / 60000;
        long r10 = ((r9 % 3600000) % 60000) / 1000;
        if (r4 < 10) goto L6;
        r3.append(r4);
    L9:
        r3.append(":");
        if (r10 < 10) goto L13;
        r3.append(r10);
    L17:
        return r3.toString();
    L13:
        if (r10 <= 0) goto L15;
        r3.append(0);
        r3.append(r10);
        goto L17
    L15:
        r3.append(0);
        r3.append(0);
        goto L17
    L6:
        if (r4 <= 0) goto L8;
        r3.append(0);
        r3.append(r4);
        goto L9
    L8:
        r3.append(0);
        r3.append(0);
        goto L9
    }

    public static void c(View r3, boolean r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r4 == false) goto L7;
        r3.setSystemUiVisibility(0);
        return;
    L7:
        int r5 = f25928a;
        if (r5 < 19) goto L12;
        r3.setSystemUiVisibility(3846);
        return;
    L12:
        if (r5 < 16) goto L15;
        r3.setSystemUiVisibility(5);
        return;
    L15:
        r3.setSystemUiVisibility(1);
    }
}
