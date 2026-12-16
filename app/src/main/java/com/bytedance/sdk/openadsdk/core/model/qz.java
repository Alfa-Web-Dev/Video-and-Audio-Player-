package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class qz {
    private boolean jdl;
    private int lej;
    private int nf;
    private String qam;
    private double sh;
    private String wc;

    public qz() {
    }

    public boolean jdl() {
        if (TextUtils.isEmpty(this.qam) == false) goto L5;
        return false;
    L5:
        if (this.nf > 0) goto L7;
        return false;
    L7:
        if (this.lej <= 0) goto L13;
        return true;
    L13:
        return false;
    }

    public int lej() {
        return this.lej;
    }

    public int nf() {
        return this.nf;
    }

    public String no() {
        return this.wc;
    }

    public String qam() {
        return this.qam;
    }

    public double sh() {
        return this.sh;
    }

    public boolean wc() {
        return this.jdl;
    }

    public void nf(int r3) {
        this.lej = r3;
    }

    public void qam(String r3) {
        this.qam = r3;
    }

    public void nf(String r3) {
        this.wc = r3;
    }

    public void qam(int r3) {
        this.nf = r3;
    }

    public void qam(boolean r3) {
        this.jdl = r3;
    }
}
