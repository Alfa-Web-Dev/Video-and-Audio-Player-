package com.bytedance.sdk.component.wc.nf.lej;

import com.bytedance.sdk.component.wc.dvi;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class sh<T> implements dvi {
    private int dvi;
    private int jdl;
    private T lej;
    private String nf;
    private com.bytedance.sdk.component.wc.no nih;
    private Map<String, String> no;
    private String qam;
    private boolean qgq;
    private T sh;
    private int wc;
    private boolean xi;

    public sh() {
    }

    @Override // com.bytedance.sdk.component.wc.dvi
    public boolean jdl() {
        return this.qgq;
    }

    @Override // com.bytedance.sdk.component.wc.dvi
    public T lej() {
        return this.sh;
    }

    @Override // com.bytedance.sdk.component.wc.dvi
    public T nf() {
        return this.lej;
    }

    @Override // com.bytedance.sdk.component.wc.dvi
    public int no() {
        return this.dvi;
    }

    public sh qam(lej r3, T r4) {
        this.lej = r4;
        this.qam = r3.qgq();
        this.nf = r3.qam();
        this.jdl = r3.nf();
        this.wc = r3.lej();
        this.xi = r3.oe();
        this.nih = r3.cd();
        this.dvi = r3.qi();
        return this;
    }

    @Override // com.bytedance.sdk.component.wc.dvi
    public Map<String, String> sh() {
        return this.no;
    }

    @Override // com.bytedance.sdk.component.wc.dvi
    public boolean wc() {
        return this.xi;
    }

    public sh qam(lej r3, T r4, Map<String, String> r5, boolean r6) {
        this.no = r5;
        this.qgq = r6;
        return qam(r3, r4);
    }

    @Override // com.bytedance.sdk.component.wc.dvi
    public String qam() {
        return this.nf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.wc.dvi
    public void qam(Object r3) {
        this.sh = this.lej;
        this.lej = r3;
    }
}
