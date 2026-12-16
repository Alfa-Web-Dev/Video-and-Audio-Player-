package com.bytedance.sdk.openadsdk.rmk;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vpf;
import com.bytedance.sdk.openadsdk.core.model.as;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.utils.il;
import com.bytedance.sdk.openadsdk.utils.wr;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class sh {
    private static volatile sh qam;

    private sh() {
    }

    private boolean lej(com.bytedance.sdk.openadsdk.rmk.qam.sh r3) {
        if (r3 != null) goto L5;
        return true;
    L5:
        return false;
    }

    public static void nf(final as r3) {
        if (wr.qam(r3) != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3.ya()) == true) goto L10;
        qam("download_gecko_start", false, new AnonymousClass14(r3));
        return;
    }

    public static sh qam() {
        if (qam != null) goto L16;
        monitor-enter(sh.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new sh();     // Catch: Throwable -> L9
    L11:
        monitor-exit(sh.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public static void sh() {
        qam("disk_log", false, new AnonymousClass7());
    }

    public void lej() {
        qam("blind_mode_status", true, new AnonymousClass5(this));
    }

    public void nf(final com.bytedance.sdk.openadsdk.rmk.qam.sh r3) {
        if (lej(r3) == false) goto L5;
        return;
    L5:
        r3.qam("show_backup_endcard");
        xp.jdl().qam(new AnonymousClass17(this, r3));
    }

    public static void nf() {
        final String r3 = "showFailLog";
        il.nf(new AnonymousClass3(r3));
    }

    public static void qam(final as r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        final long r4 = System.currentTimeMillis();
        qam("bidding_receive", false, new AnonymousClass1(r4, r3));
    }

    public static void qam(as r3, final long r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        qam("bidding_load", false, new AnonymousClass8(r4));
    }

    public static void qam(final String r3, final com.bytedance.sdk.openadsdk.sh.jdl.nf.qam r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        qam(r3, false, new AnonymousClass13(r4, r3));
    }

    public static void qam(final as r3, final JSONObject r4) {
        if (wr.qam(r3) != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r3.ya()) == true) goto L10;
        qam("download_gecko_end", false, new AnonymousClass15(r3, r4));
        return;
    }

    public void qam(final com.bytedance.sdk.openadsdk.rmk.qam.sh r3) {
        if (lej(r3) == false) goto L5;
        return;
    L5:
        r3.qam("express_ad_render");
        xp.jdl().qam(new AnonymousClass16(this, r3));
    }

    public void qam(final long r9, final long r11) {
        final long r6 = r11 - r9;
        qam("general_label", false, new AnonymousClass2(this, r9, r11, r6));
    }

    public void qam(final String r3, final JSONObject r4) {
        if (r3 == null) goto L7;
        if (r4 == null) goto L8;
        qam(r3, false, new AnonymousClass4(this, r3, r4));
        return;
    L8:
        return;
    }

    public void qam(final JSONObject r4) {
        if (r4 != null) goto L6;
        vpf.qam("adRevenuePangle", "You must pass adRevenue json to pangle");
        return;
    L6:
        Object r3 = r4.opt("device_ad_mediation_platform");
        if ((r3 instanceof String) == true) goto L9;
    L13:
        vpf.qam("adRevenuePangle", "You must pass device_ad_mediation_platform to pangle");
        return;
    L9:
        if (TextUtils.isEmpty((String) r3) == true) goto L13;
        vpf.qam("adRevenuePangle", new Object[]{"pangle", "You successfully passed the parameters to pangle. The parameters are:", r4});
        qam("ad_revenue", true, new AnonymousClass6(this, r4));
    }

    public static long qam(File r6) {
        if (r6.isFile() == true) goto L5;
        File[] r7 = r6.listFiles();
        int r3 = r7.length;
        long r4 = 0;
        int r5 = 0;
    L7:
        if (r5 >= r3) goto L9;
        r4 = r4 + qam(r7[r5]);
        r5 = r5 + 1;
        goto L7
    L9:
        return r4;
    L5:
        return r6.length();
    }

    public static void qam(String r3, boolean r4, nf r5) {
        qam(r3, r4, -1, r5);
    }

    public static void qam(String r3, boolean r4, int r5, nf r6) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (lej.qam(r3, r5) == true) goto L8;
        return;
    L8:
        xp.jdl().qam(r6, r4);
    }

    public static void qam(long r11, long r13, final String r15, final int r16) {
        if (r11 != 0) goto L5;
        return;
    L5:
        long r3 = SystemClock.elapsedRealtime();
        final long r4 = r3 - r11;
        final long r5 = r3 - r13;
        final long r7 = r13 - r11;
        qam("ad_show_cost_time", false, new AnonymousClass9(r4, r5, r7, r15, r16));
    }

    public static void qam(int r3, String r4) {
        qam(r3, r4, 0, null);
    }

    public static void qam(final int r3, final String r4, final int r5, final String r6) {
        qam("ipv6_req", false, new AnonymousClass10(r3, r5, r6, r4));
    }

    public static void qam(final String r3, final boolean r4) {
        qam("img_error_param", false, new AnonymousClass11(r4, r3));
    }

    public static void qam(final boolean r3) {
        qam("web_container_reuse", false, new AnonymousClass12(r3));
    }
}
