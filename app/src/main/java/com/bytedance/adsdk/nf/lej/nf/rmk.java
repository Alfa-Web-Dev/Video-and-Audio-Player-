package com.bytedance.adsdk.nf.lej.nf;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class rmk implements lej {
    private final boolean lej;
    private final List<lej> nf;
    private final String qam;

    public rmk(String r3, List<lej> r4, boolean r5) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
    }

    public boolean lej() {
        return this.lej;
    }

    public List<lej> nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public String toString() {
        return "ShapeGroup{name='" + this.qam + "' Shapes: " + Arrays.toString(this.nf.toArray()) + '}';
    }

    @Override // com.bytedance.adsdk.nf.lej.nf.lej
    public com.bytedance.adsdk.nf.qam.qam.lej qam(com.bytedance.adsdk.nf.xi r3, com.bytedance.adsdk.nf.no r4, com.bytedance.adsdk.nf.lej.lej.qam r5) {
        return new com.bytedance.adsdk.nf.qam.qam.sh(r3, r5, this, r4);
    }
}
