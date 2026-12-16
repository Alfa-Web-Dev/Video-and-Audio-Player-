package com.bytedance.adsdk.nf.qam.qam;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private final List<jgs> qam;

    public nf() {
        this.qam = new ArrayList();
    }

    void qam(jgs r3) {
        this.qam.add(r3);
    }

    public void qam(Path r3) {
        int r4 = this.qam.size() - 1;
    L3:
        if (r4 < 0) goto L5;
        com.bytedance.adsdk.nf.wc.wc.qam(r3, this.qam.get(r4));
        r4 = r4 - 1;
        goto L3
    }
}
