package com.bytedance.sdk.openadsdk.rmk.nf;

/* JADX INFO: loaded from: classes3.dex */
class jdl implements lej {
    private static volatile jdl qam;

    private jdl() {
    }

    @Override // com.bytedance.sdk.openadsdk.rmk.nf.lej
    public void qam(com.bytedance.sdk.openadsdk.rmk.nf r3) {
    }

    @Override // com.bytedance.sdk.openadsdk.rmk.nf.lej
    public void qam(com.bytedance.sdk.openadsdk.rmk.nf r3, boolean r4) {
    }

    public static jdl qam() {
        if (qam != null) goto L16;
        monitor-enter(jdl.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new jdl();     // Catch: Throwable -> L9
    L11:
        monitor-exit(jdl.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }
}
