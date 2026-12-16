package com.bytedance.sdk.component.wc.qam;

import com.bytedance.sdk.component.wc.no;
import com.bytedance.sdk.component.wc.wc;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class lej<T> implements wc {
    private no jdl;
    private T lej;
    private int nf;
    Map<String, String> qam;
    private String sh;

    public lej(int r3, T r4, String r5) {
        this.nf = r3;
        this.lej = r4;
        this.sh = r5;
    }

    @Override // com.bytedance.sdk.component.wc.wc
    public String lej() {
        return this.sh;
    }

    @Override // com.bytedance.sdk.component.wc.wc
    public T nf() {
        return this.lej;
    }

    public void qam(no r3) {
        this.jdl = r3;
    }

    @Override // com.bytedance.sdk.component.wc.wc
    public int qam() {
        return this.nf;
    }

    public lej(int r3, T r4, String r5, Map<String, String> r6) {
        this(r3, r4, r5);
        this.qam = r6;
    }
}
