package com.bytedance.adsdk.nf.lej;

/* JADX INFO: loaded from: classes2.dex */
public class wc {
    private final String lej;
    public final float nf;
    public final float qam;

    public wc(String r3, float r4, float r5) {
        this.lej = r3;
        this.nf = r5;
        this.qam = r4;
    }

    public boolean qam(String r5) {
        if (this.lej.equalsIgnoreCase(r5) == false) goto L6;
        return true;
    L6:
        if (this.lej.endsWith("\r") == false) goto L10;
        String r3 = this.lej;
        if (r3.substring(0, r3.length() - 1).equalsIgnoreCase(r5) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
