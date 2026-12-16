package com.bytedance.sdk.component.adexpress.qam.nf;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private static com.bytedance.sdk.component.adexpress.qam.lej.qam qam;

    public static void lej() {
        lej.qam(jdl.qgq(), nf(), "temp_pkg_info.json");
    }

    public static synchronized com.bytedance.sdk.component.adexpress.qam.lej.qam nf() {
        monitor-enter(qgq.class);
        com.bytedance.sdk.component.adexpress.qam.lej.qam r3 = qam;     // Catch: Throwable -> L7
        monitor-exit(qgq.class);
        return r3;
    L7:
        th = move-exception;
        throw th;
    }

    public static void qam() {
        FileInputStream r4 = null;
        File r6 = new File(jdl.qgq(), "temp_pkg_info.json");     // Catch: Throwable -> L17
        long r7 = r6.length();     // Catch: Throwable -> L17
        Long r5 = Long.valueOf(r7);     // Catch: Throwable -> L17
        if (r7 > 0) goto L6;
    L19:
        if (r4 == null) goto L45;
        r4.close();     // Catch: IOException -> L22
        return;
    L45:
        return;
    L6:
        if (r6.exists() == false) goto L19;
        if (r6.isFile() == false) goto L19;
        byte[] r8 = new byte[r5.intValue()];     // Catch: Throwable -> L17
        FileInputStream r9 = new FileInputStream(r6);     // Catch: Throwable -> L17
        r9.read(r8);     // Catch: Throwable -> L14
        com.bytedance.sdk.component.adexpress.qam.lej.qam r10 = com.bytedance.sdk.component.adexpress.qam.lej.qam.qam(new JSONObject(new String(r8, "utf-8")));     // Catch: Throwable -> L14
        if (r10 == null) goto L16;
        qam = r10;     // Catch: Throwable -> L14
        qam.lej();     // Catch: Throwable -> L14
    L16:
        r4 = r9;
    L14:
        Throwable th = th;
    L37:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "bes/hgqzZw==", "UuAkgQ==", 45);     // Catch: Throwable -> L30
        if (r9 == null) goto L46;
        r9.close();     // Catch: IOException -> L22
        return;
    L46:
        return;
    L30:
        th = move-exception;
        if (r9 != null) goto L43;
    L36:
        throw th;
    L43:
        r9.close();     // Catch: IOException -> L34
    L34:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "bes/hgqzZw==", "UuAkgQ==", 51);
    L22:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJsyYdD2VjCEqErU+s=", "bes/hgqzZw==", "UuAkgQ==", 51);
        return;
    L17:
        th = move-exception;
        r9 = null;
        th = th;
        goto L37
    }

    public static void sh() {
        lej.nf(jdl.qgq(), nf(), "temp_pkg_info.json");
        qam = null;
    }

    public static boolean nf(com.bytedance.sdk.component.adexpress.qam.lej.qam r3) {
        return lej.lej(nf(), r3);
    }

    public static synchronized void qam(com.bytedance.sdk.component.adexpress.qam.lej.qam r3) {
        monitor-enter(qgq.class);
        if (r3 != null) goto L13;
    L11:
        monitor-exit(qgq.class);
        return;
    L13:
    L8:
        th = move-exception;
        throw th;
    L6:
        if (r3.qgq() == false) goto L11;
        qam = r3;     // Catch: Throwable -> L8
        goto L11
    }

    public static boolean qam(String r3) {
        return lej.qam(nf(), r3);
    }
}
