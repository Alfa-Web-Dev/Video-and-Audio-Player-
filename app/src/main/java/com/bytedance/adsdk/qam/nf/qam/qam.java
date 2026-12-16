package com.bytedance.adsdk.qam.nf.qam;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class qam {
    private Object[] nf;
    private String qam;

    public qam() {
    }

    public Object[] nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public String toString() {
        return "MethodResult{methodName='" + this.qam + "', args=" + Arrays.toString(this.nf) + '}';
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void qam(Object[] r3) {
        this.nf = r3;
    }
}
