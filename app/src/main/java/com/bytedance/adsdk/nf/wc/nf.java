package com.bytedance.adsdk.nf.wc;

/* JADX INFO: loaded from: classes2.dex */
public class nf {
    private static float nf(float r4) {
        if (r4 > 0.04045f) goto L7;
        return r4 / 12.92f;
    L7:
        return (float) Math.pow((r4 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float qam(float r4) {
        if (r4 > 0.0031308f) goto L7;
        return r4 * 12.92f;
    L7:
        return (float) ((Math.pow(r4, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int qam(float r7, int r8, int r9) {
        if (r8 != r9) goto L4;
        return r8;
    L4:
        float r3 = ((r8 >> 24) & 255) / 255.0f;
        float r4 = nf(((r8 >> 16) & 255) / 255.0f);
        float r5 = nf(((r8 >> 8) & 255) / 255.0f);
        float r10 = nf((r8 & 255) / 255.0f);
        float r6 = nf(((r9 >> 16) & 255) / 255.0f);
        float r11 = r3 + (((((r9 >> 24) & 255) / 255.0f) - r3) * r7);
        float r12 = r5 + ((nf(((r9 >> 8) & 255) / 255.0f) - r5) * r7);
        float r13 = r10 + (r7 * (nf((r9 & 255) / 255.0f) - r10));
        float r14 = qam(r4 + ((r6 - r4) * r7)) * 255.0f;
        float r15 = qam(r12) * 255.0f;
        float r16 = qam(r13) * 255.0f;
        return (((Math.round(r14) << 16) | (Math.round(r11 * 255.0f) << 24)) | (Math.round(r15) << 8)) | Math.round(r16);
    }
}
