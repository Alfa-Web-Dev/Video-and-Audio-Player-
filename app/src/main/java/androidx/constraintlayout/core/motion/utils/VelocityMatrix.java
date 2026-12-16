package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class VelocityMatrix {
    private static String sTag = "VelocityMatrix";
    float mDRotate;
    float mDScaleX;
    float mDScaleY;
    float mDTranslateX;
    float mDTranslateY;
    float mRotate;

    static {
    }

    public VelocityMatrix() {
    }

    public void applyTransform(float r19, float r20, int r21, int r22, float[] r23) {
        float r3 = r23[0];
        float r5 = r23[1];
        float r7 = (r19 - 0.5f) * 2.0f;
        float r6 = (r20 - 0.5f) * 2.0f;
        float r4 = r3 + this.mDTranslateX;
        float r8 = r5 + this.mDTranslateY;
        float r9 = r4 + (this.mDScaleX * r7);
        float r10 = r8 + (this.mDScaleY * r6);
        float r11 = (float) Math.toRadians(this.mRotate);
        float r12 = (float) Math.toRadians(this.mDRotate);
        double r13 = r11;
        double r14 = r22 * r6;
        float r15 = r9 + (((float) ((((double) ((-r21) * r7)) * Math.sin(r13)) - (Math.cos(r13) * r14))) * r12);
        float r16 = r10 + (r12 * ((float) ((((double) (r21 * r7)) * Math.cos(r13)) - (r14 * Math.sin(r13)))));
        r23[0] = r15;
        r23[1] = r16;
    }

    public void clear() {
        this.mDRotate = 0.0f;
        this.mDTranslateY = 0.0f;
        this.mDTranslateX = 0.0f;
        this.mDScaleY = 0.0f;
        this.mDScaleX = 0.0f;
    }

    public void setRotationVelocity(SplineSet r3, float r4) {
        if (r3 == null) goto L5;
        this.mDRotate = r3.getSlope(r4);
        this.mRotate = r3.get(r4);
        return;
    }

    public void setScaleVelocity(SplineSet r3, SplineSet r4, float r5) {
        if (r3 == null) goto L4;
        this.mDScaleX = r3.getSlope(r5);
    L4:
        if (r4 == null) goto L7;
        this.mDScaleY = r4.getSlope(r5);
        return;
    }

    public void setTranslationVelocity(SplineSet r3, SplineSet r4, float r5) {
        if (r3 == null) goto L4;
        this.mDTranslateX = r3.getSlope(r5);
    L4:
        if (r4 == null) goto L7;
        this.mDTranslateY = r4.getSlope(r5);
        return;
    }

    public void setRotationVelocity(KeyCycleOscillator r3, float r4) {
        if (r3 == null) goto L5;
        this.mDRotate = r3.getSlope(r4);
        return;
    }

    public void setScaleVelocity(KeyCycleOscillator r3, KeyCycleOscillator r4, float r5) {
        if (r3 == null) goto L4;
        this.mDScaleX = r3.getSlope(r5);
    L4:
        if (r4 == null) goto L7;
        this.mDScaleY = r4.getSlope(r5);
        return;
    }

    public void setTranslationVelocity(KeyCycleOscillator r3, KeyCycleOscillator r4, float r5) {
        if (r3 == null) goto L4;
        this.mDTranslateX = r3.getSlope(r5);
    L4:
        if (r4 == null) goto L7;
        this.mDTranslateY = r4.getSlope(r5);
        return;
    }
}
