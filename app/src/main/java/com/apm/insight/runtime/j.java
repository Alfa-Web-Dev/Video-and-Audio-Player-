package com.apm.insight.runtime;

import com.apm.insight.MonitorCrash;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static MonitorCrash f24297a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f24298b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f24299c;

    static {
    }

    public static MonitorCrash a() {
        if (f24297a != null) goto L6;
        MonitorCrash r3 = MonitorCrash.initSDK(com.apm.insight.e.g(), "239017", 200001190, "2.0.0.11", "com.apm.insight");
        f24297a = r3;
        r3.config().setChannel("release");
    L6:
        return f24297a;
    }

    public static void a(Throwable r3, String r4) {
        if (com.apm.insight.e.g() != null) goto L6;
        return;
    L6:
        if (f24298b != (-1)) goto L8;
        f24298b = 5;
    L8:
        int r5 = f24299c;
        if (r5 >= f24298b) goto L12;
        f24299c = r5 + 1;
        a().reportCustomErr(r4, "INNER", r3);
        return;
    }
}
