package androidx.transition;

import android.animation.TypeEvaluator;

/* JADX INFO: loaded from: classes2.dex */
class FloatArrayEvaluator implements TypeEvaluator<float[]> {
    private float[] mArray;

    FloatArrayEvaluator(float[] r3) {
        this.mArray = r3;
    }

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ float[] evaluate(float r3, float[] r4, float[] r5) {
        return evaluate2(r3, r4, r5);
    }

    /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
    public float[] evaluate2(float r5, float[] r6, float[] r7) {
        float[] r3 = this.mArray;
        if (r3 != null) goto L5;
        r3 = new float[r6.length];
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r3.length) goto L9;
        float r8 = r6[r4];
        r3[r4] = r8 + ((r7[r4] - r8) * r5);
        r4 = r4 + 1;
        goto L7
    L9:
        return r3;
    }
}
