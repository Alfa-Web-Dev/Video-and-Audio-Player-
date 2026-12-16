package com.airbnb.lottie.utils;

/* JADX INFO: loaded from: classes2.dex */
public class GammaEvaluator {
    private static float a(float r4) {
        if (r4 > 0.04045f) goto L7;
        return r4 / 12.92f;
    L7:
        return (float) Math.pow((r4 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    private static float b(float r4) {
        if (r4 > 0.0031308f) goto L7;
        return r4 * 12.92f;
    L7:
        return (float) ((Math.pow(r4, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static int c(float r7, int r8, int r9) {
        if (r8 != r9) goto L5;
    L6:
        return r8;
    L5:
        if (r7 <= 0.0f) goto L6;
        if (r7 < 1.0f) goto L10;
        return r9;
    L10:
        float r3 = ((r8 >> 24) & 255) / 255.0f;
        float r4 = a(((r8 >> 16) & 255) / 255.0f);
        float r5 = a(((r8 >> 8) & 255) / 255.0f);
        float r10 = a((r8 & 255) / 255.0f);
        float r6 = a(((r9 >> 16) & 255) / 255.0f);
        float r11 = r3 + (((((r9 >> 24) & 255) / 255.0f) - r3) * r7);
        float r12 = r5 + ((a(((r9 >> 8) & 255) / 255.0f) - r5) * r7);
        float r13 = r10 + (r7 * (a((r9 & 255) / 255.0f) - r10));
        float r14 = b(r4 + ((r6 - r4) * r7)) * 255.0f;
        float r15 = b(r12) * 255.0f;
        float r16 = b(r13) * 255.0f;
        return (((Math.round(r14) << 16) | (Math.round(r11 * 255.0f) << 24)) | (Math.round(r15) << 8)) | Math.round(r16);
    }
}
