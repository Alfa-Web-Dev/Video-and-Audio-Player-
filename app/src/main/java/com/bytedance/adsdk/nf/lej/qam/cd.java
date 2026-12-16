package com.bytedance.adsdk.nf.lej.qam;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
abstract class cd<V, O> implements mug<V, O> {
    final List<com.bytedance.adsdk.nf.no.qam<V>> qam;

    cd(List<com.bytedance.adsdk.nf.no.qam<V>> r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public List<com.bytedance.adsdk.nf.no.qam<V>> lej() {
        return this.qam;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public boolean nf() {
        if (this.qam.isEmpty() == false) goto L5;
    L10:
        return true;
    L5:
        if (this.qam.size() == 1) goto L7;
    L9:
        return false;
    L7:
        if (this.qam.get(0).jdl() == false) goto L9;
        goto L9
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        if (this.qam.isEmpty() == true) goto L6;
        r3.append("values=");
        r3.append(Arrays.toString(this.qam.toArray()));
    L6:
        return r3.toString();
    }
}
