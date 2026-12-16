package com.bytedance.sdk.component.nf.qam.qam.qam;

import com.bytedance.sdk.component.nf.qam.cd;
import com.bytedance.sdk.component.nf.qam.oe;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class lej implements com.bytedance.sdk.component.nf.qam.qgq.qam {
    int lej;
    oe nf;
    List<com.bytedance.sdk.component.nf.qam.qgq> qam;

    lej(List<com.bytedance.sdk.component.nf.qam.qgq> r3, oe r4) {
        this.lej = 0;
        this.qam = r3;
        this.nf = r4;
    }

    @Override // com.bytedance.sdk.component.nf.qam.qgq.qam
    public oe qam() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.nf.qam.qgq.qam
    public cd qam(oe r3) throws IOException {
        this.nf = r3;
        int r4 = this.lej + 1;
        this.lej = r4;
        if (r4 < this.qam.size()) goto L7;
        return null;
    L7:
        return this.qam.get(this.lej).qam(this);
    }
}
