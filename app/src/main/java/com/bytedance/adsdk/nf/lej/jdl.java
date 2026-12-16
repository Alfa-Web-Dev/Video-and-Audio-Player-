package com.bytedance.adsdk.nf.lej;

import com.bytedance.adsdk.nf.cd;

/* JADX INFO: loaded from: classes2.dex */
public class jdl {
    private static final jdl qam = null;
    private final cd<String, com.bytedance.adsdk.nf.no> nf;

    static {
        qam = new jdl();
    }

    jdl() {
        this.nf = new cd(20);
    }

    public static jdl qam() {
        return qam;
    }

    public com.bytedance.adsdk.nf.no qam(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return this.nf.qam(r3);
    }

    public void qam(String r3, com.bytedance.adsdk.nf.no r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.nf.qam(r3, r4);
    }
}
