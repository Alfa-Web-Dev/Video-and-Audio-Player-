package com.bytedance.sdk.component.utils;

/* JADX INFO: loaded from: classes2.dex */
public class qi {
    private static String lej = "";
    private static int nf = 4;
    private static boolean qam = false;

    static {
    }

    public static boolean lej() {
        return qam;
    }

    public static void nf() {
        qam = false;
        qam(7);
    }

    public static void qam(String r3) {
        lej = r3;
    }

    public static void qam(int r3) {
        nf = r3;
    }

    public static void qam() {
        qam = true;
        qam(3);
    }
}
