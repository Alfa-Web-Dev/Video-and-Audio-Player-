package com.bytedance.sdk.component.nf.qam;

/* JADX INFO: loaded from: classes2.dex */
public final class wc {
    private final String[] qam;

    public wc(String[] r3) {
        this.qam = r3;
    }

    public String nf(int r3) {
        return this.qam[(r3 * 2) + 1];
    }

    public int qam() {
        return this.qam.length / 2;
    }

    public String qam(int r3) {
        return this.qam[r3 * 2];
    }
}
