package com.bytedance.sdk.component.xi;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private static com.bytedance.sdk.component.qam qam;

    public static void qam(com.bytedance.sdk.component.qam r3) {
        qam = r3;
    }

    public static void qam(Runnable r3) {
        com.bytedance.sdk.component.qam r4 = qam;
        if (r4 != null) goto L5;
        return;
    L5:
        r4.qam(r3);
    }
}
