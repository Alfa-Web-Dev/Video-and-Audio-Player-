package com.bytedance.sdk.openadsdk.nih;

import com.bytedance.sdk.component.wc.bb;
import com.bytedance.sdk.component.wc.xi;

/* JADX INFO: loaded from: classes3.dex */
public class jdl implements bb {
    private static int qam;
    private final String jdl;
    private long lej;
    private long nf;
    private boolean sh;

    static {
    }

    public jdl() {
        this.nf = 0;
        qam++;
        this.jdl = "image_request_" + qam;
    }

    private String lej(String r3, xi r4) {
        return r3;
    }

    @Override // com.bytedance.sdk.component.wc.bb
    public void nf(String r5, xi r6) {
        this.lej += System.currentTimeMillis() - this.nf;
        lej(r5, r6);
    }

    @Override // com.bytedance.sdk.component.wc.bb
    public void qam(String r3, xi r4) {
        if (this.sh == true) goto L5;
        r4.qam();
        r4.nf();
        r4.lej();
        this.sh = true;
    L5:
        this.nf = System.currentTimeMillis();
        lej(r3, r4);
    }
}
