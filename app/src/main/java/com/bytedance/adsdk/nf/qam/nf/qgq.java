package com.bytedance.adsdk.nf.qam.nf;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class qgq {
    private final List<com.bytedance.adsdk.nf.lej.nf.qgq> lej;
    private final List<qam<Integer, Integer>> nf;
    private final List<qam<com.bytedance.adsdk.nf.lej.nf.cd, Path>> qam;

    public qgq(List<com.bytedance.adsdk.nf.lej.nf.qgq> r4) {
        this.lej = r4;
        this.qam = new ArrayList(r4.size());
        this.nf = new ArrayList(r4.size());
        int r3 = 0;
    L4:
        if (r3 >= r4.size()) goto L6;
        this.qam.add(r4.get(r3).nf().sh());
        com.bytedance.adsdk.nf.lej.qam.sh r5 = r4.get(r3).lej();
        this.nf.add(r5.qam());
        r3 = r3 + 1;
        goto L4
    }

    public List<qam<Integer, Integer>> lej() {
        return this.nf;
    }

    public List<qam<com.bytedance.adsdk.nf.lej.nf.cd, Path>> nf() {
        return this.qam;
    }

    public List<com.bytedance.adsdk.nf.lej.nf.qgq> qam() {
        return this.lej;
    }
}
