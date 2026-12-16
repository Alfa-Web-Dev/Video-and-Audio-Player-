package com.bytedance.adsdk.nf.lej.qam;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class lej extends cd<com.bytedance.adsdk.nf.lej.nf.sh, com.bytedance.adsdk.nf.lej.nf.sh> {
    public lej(List<com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.sh>> r3) {
        super(qam(r3));
    }

    private static List<com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.sh>> qam(List<com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.sh>> r3) {
        int r4 = 0;
    L4:
        if (r4 >= r3.size()) goto L6;
        r3.set(r4, qam(r3.get(r4)));
        r4 = r4 + 1;
        goto L4
    L6:
        return r3;
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.cd, com.bytedance.adsdk.nf.lej.qam.mug
    public /* bridge */ /* synthetic */ List lej() {
        return super.lej();
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.cd, com.bytedance.adsdk.nf.lej.qam.mug
    public /* bridge */ /* synthetic */ boolean nf() {
        return super.nf();
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.cd
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    private static com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.sh> qam(com.bytedance.adsdk.nf.no.qam<com.bytedance.adsdk.nf.lej.nf.sh> r4) {
        com.bytedance.adsdk.nf.lej.nf.sh r3 = r4.qam;
        com.bytedance.adsdk.nf.lej.nf.sh r5 = r4.nf;
        if (r3 == null) goto L10;
        if (r5 != null) goto L6;
        return r4;
    L6:
        if (r3.qam().length == r5.qam().length) goto L12;
        float[] r6 = qam(r3.qam(), r5.qam());
        return r4.qam(r3.qam(r6), r5.qam(r6));
    L12:
        return r4;
    L10:
        return r4;
    }

    static float[] qam(float[] r6, float[] r7) {
        int r3 = r6.length + r7.length;
        float[] r4 = new float[r3];
        System.arraycopy(r6, 0, r4, 0, r6.length);
        System.arraycopy(r7, 0, r4, r6.length, r7.length);
        Arrays.sort(r4);
        float r8 = Float.NaN;
        int r9 = 0;
        int r5 = 0;
    L3:
        if (r9 >= r3) goto L9;
        float r10 = r4[r9];
        if (r10 == r8) goto L7;
        r4[r5] = r10;
        r5 = r5 + 1;
        r8 = r4[r9];
    L7:
        r9 = r9 + 1;
        goto L3
    L9:
        return Arrays.copyOfRange(r4, 0, r5);
    }

    @Override // com.bytedance.adsdk.nf.lej.qam.mug
    public com.bytedance.adsdk.nf.qam.nf.qam<com.bytedance.adsdk.nf.lej.nf.sh, com.bytedance.adsdk.nf.lej.nf.sh> qam() {
        return new com.bytedance.adsdk.nf.qam.nf.jdl(this.qam);
    }
}
