package com.bytedance.sdk.component.no.qam;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static volatile List<Object> qam;

    static {
        qam = new ArrayList();
    }

    public static void jdl() {
        sh r3 = sh.qam;
    }

    public static void lej() {
        qam(false);
        sh.qam.qam();
    }

    public static boolean nf() {
        if (no.wc().qi() != null) goto L5;
        return true;
    L5:
        if (no.wc().jdl() == null) goto L11;
        return false;
    L11:
        return true;
    }

    public static void qam(qam r3, Context r4) {
        sh.qam.qam(r3, r4);
    }

    public static void sh() {
        sh.qam.nf();
    }

    public static void qam(boolean r3) {
        sh.qam.qam(r3);
    }

    public static List<Object> qam() {
        return qam;
    }

    public static void qam(String r3, boolean r4) {
        sh.qam.qam(r3, r4);
    }

    public static void qam(String r7, List<String> r8, boolean r9, int r10, String r11) {
        sh.qam.qam(r7, r8, r9, null, r10, r11);
    }

    public static void qam(com.bytedance.sdk.component.no.qam.sh.qam r3) {
        sh.qam.qam(r3);
    }
}
