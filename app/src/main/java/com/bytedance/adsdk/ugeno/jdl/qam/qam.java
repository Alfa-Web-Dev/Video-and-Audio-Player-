package com.bytedance.adsdk.ugeno.jdl.qam;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private volatile Map<String, lej> qam;

    public qam() {
        this.qam = new HashMap();
    }

    public lej qam(String r3) {
        if (this.qam.containsKey(r3) == true) goto L5;
    L8:
        nf r4 = new nf();
        this.qam.put(r3, r4);
        return r4;
    L5:
        if (this.qam.get(r3) == null) goto L8;
        return this.qam.get(r3);
    }

    public void qam(String r3, lej r4) {
        if (this.qam.containsKey(r3) == true) goto L5;
    L7:
        this.qam.put(r3, r4);
        return;
    L5:
        if (this.qam.get(r3) == null) goto L7;
    }
}
