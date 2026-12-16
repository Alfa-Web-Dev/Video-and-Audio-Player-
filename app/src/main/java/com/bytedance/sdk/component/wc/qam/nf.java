package com.bytedance.sdk.component.wc.qam;

import com.bytedance.sdk.component.wc.cd;
import com.bytedance.sdk.component.wc.jdl;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements jdl {
    private boolean lej;
    private boolean nf;
    private String qam;
    private cd sh;

    public nf(String r3, boolean r4, boolean r5, cd r6) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
    }

    @Override // com.bytedance.sdk.component.wc.jdl
    public boolean lej() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.wc.jdl
    public boolean nf() {
        return this.nf;
    }

    @Override // com.bytedance.sdk.component.wc.jdl
    public String qam() {
        return this.qam;
    }
}
