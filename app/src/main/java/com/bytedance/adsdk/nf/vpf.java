package com.bytedance.adsdk.nf;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class vpf {
    private boolean nf;
    private final Map<String, String> qam;

    public final String nf(String r3, String r4) {
        if (this.nf == true) goto L5;
    L8:
        String r5 = qam(r3, r4);
        if (this.nf == false) goto L11;
        this.qam.put(r4, r5);
    L11:
        return r5;
    L5:
        if (this.qam.containsKey(r4) == false) goto L8;
        return this.qam.get(r4);
    }

    public String qam(String r3) {
        return r3;
    }

    public String qam(String r3, String r4) {
        return qam(r4);
    }
}
