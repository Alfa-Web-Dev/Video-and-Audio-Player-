package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
abstract class LookupTableInterpolator implements Interpolator {
    private final float mStepSize;
    private final float[] mValues;

    protected LookupTableInterpolator(float[] r3) {
        this.mValues = r3;
        this.mStepSize = 1.0f / (r3.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float r4) {
        if (r4 < 1.0f) goto L6;
        return 1.0f;
    L6:
        if (r4 > 0.0f) goto L8;
        return 0.0f;
    L8:
        float[] r3 = this.mValues;
        int r5 = Math.min((int) ((r3.length - 1) * r4), r3.length - 2);
        float r6 = this.mStepSize;
        float r7 = (r4 - (r5 * r6)) / r6;
        float[] r8 = this.mValues;
        float r9 = r8[r5];
        return r9 + (r7 * (r8[r5 + 1] - r9));
    }
}
