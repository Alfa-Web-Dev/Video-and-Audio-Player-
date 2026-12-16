package com.bytedance.adsdk.nf.lej;

import com.bytedance.adsdk.nf.lej.nf.rmk;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private final String jdl;
    private final double lej;
    private final char nf;
    private final List<rmk> qam;
    private final double sh;
    private final String wc;

    public sh(List<rmk> r3, char r4, double r5, double r6, String r7, String r8) {
        this.qam = r3;
        this.nf = r4;
        this.lej = r5;
        this.sh = r6;
        this.jdl = r7;
        this.wc = r8;
    }

    public static int qam(char r3, String r4, String r5) {
        return (((r3 * 31) + r4.hashCode()) * 31) + r5.hashCode();
    }

    public int hashCode() {
        return qam(this.nf, this.wc, this.jdl);
    }

    public double nf() {
        return this.sh;
    }

    public List<rmk> qam() {
        return this.qam;
    }
}
