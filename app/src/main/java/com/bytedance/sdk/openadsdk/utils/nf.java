package com.bytedance.sdk.openadsdk.utils;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.SoftReference;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class nf {
    private static Boolean jdl;
    private static Boolean lej;
    private static Boolean nf;
    private static Boolean no;
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.as> qam;
    private static Boolean qgq;
    private static Boolean sh;
    private static Boolean wc;
    private static volatile com.bytedance.sdk.component.qgq.lej.jdl xi;

    static {
    }

    public static boolean jdl() {
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5R8KXZuc=", 105);
        return false;
    L4:
        if (wc != null) goto L8;
        wc = Boolean.valueOf(com.bytedance.sdk.openadsdk.sks.jdl.qam("lp_optimize", false));     // Catch: Throwable -> L6
    L8:
        return wc.booleanValue();
    }

    public static boolean lej() {
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5RciBTvZZohS3", 73);
        return false;
    L4:
        if (sh != null) goto L12;
        boolean r3 = true;
        if (com.bytedance.sdk.openadsdk.sks.jdl.qam("iv_rv_load_show_new", 0) == 1) goto L9;
        r3 = false;
    L9:
        sh = Boolean.valueOf(r3);     // Catch: Throwable -> L10
    L12:
        return sh.booleanValue();
    }

    public static boolean nf() {
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5RNKMXt5NgBSEJ1bvJJsxuX3VmQ==", 57);
        return false;
    L4:
        if (lej != null) goto L12;
        boolean r3 = true;
        if (com.bytedance.sdk.openadsdk.sks.jdl.qam("net_opt_multiple_domain_retry", 0) == 1) goto L9;
        r3 = false;
    L9:
        lej = Boolean.valueOf(r3);     // Catch: Throwable -> L10
    L12:
        return lej.booleanValue();
    }

    public static boolean no() {
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XuAslw+5WdWPTcVYnwKCKUnIJI0=", 129);
        return true;
    L4:
        if (qgq != null) goto L11;
        boolean r3 = false;
        if (com.bytedance.sdk.openadsdk.sks.jdl.qam("progress_bar_fix", 0) != 1) goto L8;
        r3 = true;
    L8:
        qgq = Boolean.valueOf(r3);     // Catch: Throwable -> L9
    L11:
        return qgq.booleanValue();
    }

    public static boolean qam() {
        if (nf != null) goto L12;
        boolean r3 = false;
        if (com.bytedance.sdk.openadsdk.sks.jdl.qam("stability_sinking", 0) != 1) goto L7;
        r3 = true;
    L7:
        nf = Boolean.valueOf(r3);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "Uv0PgBCRZsmJXthPqR+hKlfrKQ==", 36);
        nf = Boolean.FALSE;
    L12:
        return nf.booleanValue();
    }

    public static com.bytedance.sdk.openadsdk.core.model.as qgq() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.as> r3 = qam;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.get();
    }

    public static boolean sh() {
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "Uv0Amg21fciSb9lcjh2lLA==", 88);
        return false;
    L4:
        if (jdl != null) goto L8;
        jdl = Boolean.valueOf(com.bytedance.sdk.openadsdk.sks.jdl.qam("lp_redirect_monitor", false));     // Catch: Throwable -> L6
    L8:
        return jdl.booleanValue();
    }

    public static boolean wc() {
    L6:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "Uv0ElAGUYNSURcVEukOFJlrsIZAH", Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE);
        return false;
    L4:
        if (no != null) goto L8;
        no = Boolean.valueOf(com.bytedance.sdk.openadsdk.sks.jdl.qam("iab_history_v2_enabled", false));     // Catch: Throwable -> L6
    L8:
        return no.booleanValue();
    }

    public static com.bytedance.sdk.component.qgq.lej.jdl xi() {
        if (xi != null) goto L5;
        com.bytedance.sdk.component.qgq.lej.jdl r3 = new com.bytedance.sdk.component.qgq.lej.jdl();
        JSONObject r4 = (JSONObject) com.bytedance.sdk.openadsdk.sks.jdl.qam("net_multi_domain_config", null, com.bytedance.sdk.openadsdk.sks.nf.qam);     // Catch: Throwable -> L14
        if (r4 == null) goto L16;
        boolean r5 = false;
        if (r4.optInt("enable", 0) != 1) goto L12;
        r5 = true;
    L12:
        r3.qam = r5;     // Catch: Throwable -> L14
        r3.nf = r4.optInt("fail_count", 10);     // Catch: Throwable -> L14
        r3.lej = r4.optLong("interval", 1800000);     // Catch: Throwable -> L14
    L16:
        xi = r3;
        Objects.toString(xi);
        return xi;
    L14:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "euoYgQqweg==", "XOs5uwaoTciNS95Trx6uLlLp", 177);
        th.getMessage();
        goto L16
    L5:
        return xi;
    }

    public static void qam(com.bytedance.sdk.openadsdk.core.model.as r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        qam = new SoftReference(r3);
    }
}
