package com.bytedance.sdk.openadsdk.component.reward.lej;

import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.model.szh;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class qgq {
    private static Integer lej;
    private static Integer nf;
    private static Boolean qam;
    private static Integer sh;

    public static boolean jdl() {
        if (sh() != 1) goto L5;
    L9:
        return true;
    L5:
        if (sh() == 2) goto L9;
        return false;
    }

    public static boolean lej() {
        if (qam() != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean nf() {
        if (qam() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean no() {
        if (qam != null) goto L10;
        boolean r3 = true;
        if (com.bytedance.sdk.openadsdk.sks.jdl.qam("unify_web_close_backup_config", "enable", 1) == 1) goto L8;
        r3 = false;
    L8:
        qam = Boolean.valueOf(r3);
    L10:
        return qam.booleanValue();
    }

    public static int qam() {
        if (sh != null) goto L11;
        int r3 = 2;
        int r4 = com.bytedance.sdk.openadsdk.sks.jdl.qam("unify_web_refresh", 2);
        if (r4 < 0) goto L9;
        if (r4 > 2) goto L9;
        r3 = r4;
    L9:
        sh = Integer.valueOf(r3);
    L11:
        return sh.intValue();
    }

    public static int qgq() {
        if (nf != null) goto L10;
        int r3 = 10000;
        int r4 = com.bytedance.sdk.openadsdk.sks.jdl.qam("unify_web_close_backup_config", "interval", 10000);
        if (r4 <= 1000) goto L8;
        r3 = r4;
    L8:
        nf = Integer.valueOf(r3);
    L10:
        return nf.intValue();
    }

    public static int sh() {
        if (lej != null) goto L12;
        int r3 = 1;
        int r4 = com.bytedance.sdk.openadsdk.sks.jdl.qam("unify_web_config", "video_preload_type", 1);
        if (r4 >= 0) goto L7;
    L10:
        lej = Integer.valueOf(r3);
        goto L12
    L7:
        if (r4 > 2) goto L10;
        r3 = r4;
    L12:
        return lej.intValue();
    }

    public static boolean wc() {
        if (sh() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean qam(as r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (r7.tj() != 2) goto L8;
        boolean r3 = true;
    L10:
        if (r7.ri() != 11) goto L12;
        boolean r4 = true;
    L13:
        boolean r5 = r7.dp();
        szh r8 = r7.hdy();
        if (r8 != null) goto L16;
    L20:
        boolean r9 = false;
    L21:
        if (r3 == false) goto L26;
        if (r4 == false) goto L26;
        if (r5 == true) goto L26;
        if (r9 == true) goto L26;
        return true;
    L26:
        return false;
    L16:
        if (r8.qam() != 1) goto L18;
    L19:
        r9 = true;
        goto L21
    L18:
        if (r8.qam() != 2) goto L20;
    L12:
        r4 = false;
        goto L13
    L8:
        r3 = false;
        goto L10
    }

    public static void qam(final int r3, final String r4, final as r5, final Map<String, String> r6) {
        com.bytedance.sdk.openadsdk.rmk.sh.qam("unify_web_preload_video", false, new AnonymousClass1(r3, r4, r5, r6));
    }
}
