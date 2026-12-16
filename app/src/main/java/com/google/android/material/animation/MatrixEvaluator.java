package com.google.android.material.animation;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class MatrixEvaluator implements TypeEvaluator<Matrix> {
    private final float[] tempEndValues;
    private final Matrix tempMatrix;
    private final float[] tempStartValues;

    public MatrixEvaluator() {
        this.tempStartValues = new float[9];
        this.tempEndValues = new float[9];
        this.tempMatrix = new Matrix();
    }

    @Override // android.animation.TypeEvaluator
    @NonNull
    public /* bridge */ /* synthetic */ Matrix evaluate(float r3, @NonNull Matrix r4, @NonNull Matrix r5) {
        return evaluate2(r3, r4, r5);
    }

    @NonNull
    /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
    public Matrix evaluate2(float r3, @NonNull Matrix r4, @NonNull Matrix r5) {
        r4.getValues(this.tempStartValues);
        r5.getValues(this.tempEndValues);
        int r6 = 0;
    L4:
        if (r6 >= 9) goto L6;
        float[] r7 = this.tempEndValues;
        float r8 = r7[r6];
        float r9 = this.tempStartValues[r6];
        r7[r6] = r9 + ((r8 - r9) * r3);
        r6 = r6 + 1;
        goto L4
    L6:
        this.tempMatrix.setValues(this.tempEndValues);
        return this.tempMatrix;
    }
}
