package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class lej {
    public AdSlot jdl;
    public int lej;
    public int nf;
    public int no;
    public String qam;
    public ArrayList<Integer> sh;
    public String wc;

    public lej() {
        this.lej = 1;
    }

    public ArrayList<Integer> jdl() {
        return this.sh;
    }

    public int lej() {
        return this.lej;
    }

    public int nf() {
        return this.nf;
    }

    public String qam() {
        return this.qam;
    }

    public AdSlot sh() {
        return this.jdl;
    }

    public void lej(int r3) {
        this.no = r3;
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

    public void qam(AdSlot r3) {
        this.jdl = r3;
    }

    public void qam(ArrayList<Integer> r3) {
        this.sh = r3;
    }

    public static void qam(final lej r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.sh() == null) goto L15;
        int r4 = r3.nf();
        if (r4 < 0) goto L9;
        return;
    L9:
        if (r4 == (-8)) goto L16;
        com.bytedance.sdk.openadsdk.rmk.sh.qam("rd_client_custom_error", false, new AnonymousClass1(r3));
        return;
    L16:
        return;
    }
}
