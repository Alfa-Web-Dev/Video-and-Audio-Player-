package androidx.core.content.res;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
final class ViewingConditions {
    static final ViewingConditions DEFAULT = null;
    private final float mAw;
    private final float mC;
    private final float mFl;
    private final float mFlRoot;
    private final float mN;
    private final float mNbb;
    private final float mNc;
    private final float mNcb;
    private final float[] mRgbD;
    private final float mZ;

    static {
        DEFAULT = make(CamUtils.WHITE_POINT_D65, (float) ((((double) CamUtils.yFromLStar(50.0f)) * 63.66197723675813d) / 100.0d), 50.0f, 2.0f, false);
    }

    private ViewingConditions(float r3, float r4, float r5, float r6, float r7, float r8, float[] r9, float r10, float r11, float r12) {
        this.mN = r3;
        this.mAw = r4;
        this.mNbb = r5;
        this.mNcb = r6;
        this.mC = r7;
        this.mNc = r8;
        this.mRgbD = r9;
        this.mFl = r10;
        this.mFlRoot = r11;
        this.mZ = r12;
    }

    @NonNull
    static ViewingConditions make(@NonNull float[] r22, float r23, float r24, float r25, boolean r26) {
        float[][] r3 = CamUtils.XYZ_TO_CAM16RGB;
        float r4 = r22[0];
        float[] r5 = r3[0];
        float r6 = r5[0] * r4;
        float r7 = r22[1];
        float r8 = r6 + (r5[1] * r7);
        float r9 = r22[2];
        float r10 = r8 + (r5[2] * r9);
        float[] r11 = r3[1];
        float r12 = ((r11[0] * r4) + (r11[1] * r7)) + (r11[2] * r9);
        float[] r13 = r3[2];
        float r14 = ((r4 * r13[0]) + (r7 * r13[1])) + (r9 * r13[2]);
        float r15 = (r25 / 10.0f) + 0.8f;
        if (r15 < 0.9d) goto L6;
        float r16 = CamUtils.lerp(0.59f, 0.69f, (r15 - 0.9f) * 10.0f);
    L5:
        float r17 = r16;
        if (r26 == false) goto L10;
        float r18 = 1.0f;
    L11:
        double r19 = r18;
        if (r19 <= 1.0d) goto L15;
        r18 = 1.0f;
    L17:
        float[] r110 = {(((100.0f / r10) * r18) + 1.0f) - r18, (((100.0f / r12) * r18) + 1.0f) - r18, (((100.0f / r14) * r18) + 1.0f) - r18};
        float r20 = 1.0f / ((5.0f * r23) + 1.0f);
        float r111 = ((r20 * r20) * r20) * r20;
        float r21 = 1.0f - r111;
        float r112 = (r111 * r23) + (((0.1f * r21) * r21) * ((float) Math.cbrt(((double) r23) * 5.0d)));
        float r113 = CamUtils.yFromLStar(r24) / r22[1];
        double r27 = r113;
        float r28 = ((float) Math.sqrt(r27)) + 1.48f;
        float r114 = 0.725f / ((float) Math.pow(r27, 0.2d));
        float[] r29 = {(float) Math.pow(((double) ((r110[0] * r112) * r10)) / 100.0d, 0.42d), (float) Math.pow(((double) ((r110[1] * r112) * r12)) / 100.0d, 0.42d), (float) Math.pow(((double) ((r110[2] * r112) * r14)) / 100.0d, 0.42d)};
        float r30 = r29[0];
        float r31 = (r30 * 400.0f) / (r30 + 27.13f);
        float r32 = r29[1];
        float r33 = (r32 * 400.0f) / (r32 + 27.13f);
        float r34 = r29[2];
        float[] r35 = {r31, r33, (400.0f * r34) / (r34 + 27.13f)};
        return new ViewingConditions(r113, (((r35[0] * 2.0f) + r35[1]) + (r35[2] * 0.05f)) * r114, r114, r114, r17, r15, r110, r112, (float) Math.pow(r112, 0.25d), r28);
    L15:
        if (r19 >= 0.0d) goto L17;
        r18 = 0.0f;
        goto L17
    L10:
        r18 = (1.0f - (((float) Math.exp(((-r23) - 42.0f) / 92.0f)) * 0.2777778f)) * r15;
        goto L11
    L6:
        r16 = CamUtils.lerp(0.525f, 0.59f, (r15 - 0.8f) * 10.0f);
        goto L5
    }

    float getAw() {
        return this.mAw;
    }

    float getC() {
        return this.mC;
    }

    float getFl() {
        return this.mFl;
    }

    float getFlRoot() {
        return this.mFlRoot;
    }

    float getN() {
        return this.mN;
    }

    float getNbb() {
        return this.mNbb;
    }

    float getNc() {
        return this.mNc;
    }

    float getNcb() {
        return this.mNcb;
    }

    @NonNull
    float[] getRgbD() {
        return this.mRgbD;
    }

    float getZ() {
        return this.mZ;
    }
}
