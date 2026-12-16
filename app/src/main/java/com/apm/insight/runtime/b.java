package com.apm.insight.runtime;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f24269a = -30000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static File f24270b;

    static {
    }

    public static void a(long r7) {
        if ((r7 - f24269a) < 30000) goto L14;
        f24269a = r7;
        if (f24270b != null) goto L9;
        long r8 = System.currentTimeMillis();     // Catch: IOException -> L11
        f24270b = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/TrackInfo/" + ((r8 - (r8 % 86400000)) / 86400000) + "/" + com.apm.insight.e.f());     // Catch: IOException -> L11
    L9:
        com.apm.insight.l.f.a(f24270b, String.valueOf(System.currentTimeMillis()), false);     // Catch: IOException -> L11
        return;
    L15:
        return;
    }

    public static String a(long r7, String r9) {
        return com.apm.insight.l.f.a(new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/TrackInfo/" + ((r7 - (r7 % 86400000)) / 86400000) + "/" + r9), "\n");
    L4:
        th = move-exception;
        return th.getMessage();
    }

    public static void a() {
        File r3 = new File(com.apm.insight.l.j.j(com.apm.insight.e.g()), "apminsight/TrackInfo/");
        String[] r4 = r3.list();
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.length <= 5) goto L11;
        Arrays.sort(r4);
        int r5 = 0;
    L9:
        if (r5 >= (r4.length - 5)) goto L14;
        com.apm.insight.l.f.a(new File(r3, r4[r5]));
        r5 = r5 + 1;
        goto L9
    L14:
        return;
    }
}
