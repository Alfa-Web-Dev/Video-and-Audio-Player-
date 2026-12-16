package com.bytedance.sdk.openadsdk.core;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    private static volatile lej qam;

    static {
    }

    private lej() {
    }

    public static lej qam() {
        if (qam != null) goto L16;
        monitor-enter(lej.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new lej();     // Catch: Throwable -> L9
    L11:
        monitor-exit(lej.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public String nf(String r3, String r4) {
        return com.bytedance.sdk.openadsdk.bb.sh.qam.nf("ttopenadsdk", r3, r4);
    }

    public int nf(String r3, int r4) {
        return com.bytedance.sdk.openadsdk.bb.sh.qam.qam("ttopenadsdk", r3, r4);
    }

    public Long nf(String r3, long r4) {
        return Long.valueOf(com.bytedance.sdk.openadsdk.bb.sh.qam.qam("ttopenadsdk", r3, r4));
    }

    public void qam(String r3, String r4) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("ttopenadsdk", r3, r4);
    }

    public void qam(String r3, int r4) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("ttopenadsdk", r3, Integer.valueOf(r4));
    }

    public void qam(String r3, long r4) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("ttopenadsdk", r3, Long.valueOf(r4));
    }

    public void qam(String r3) {
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("ttopenadsdk", r3);
    }
}
