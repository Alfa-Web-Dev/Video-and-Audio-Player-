package com.google.android.material.internal;

import android.animation.TypeEvaluator;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class RectEvaluator implements TypeEvaluator<Rect> {
    private final Rect rect;

    public RectEvaluator(@NonNull Rect r3) {
        this.rect = r3;
    }

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ Rect evaluate(float r3, @NonNull Rect r4, @NonNull Rect r5) {
        return evaluate2(r3, r4, r5);
    }

    /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
    public Rect evaluate2(float r5, @NonNull Rect r6, @NonNull Rect r7) {
        int r3 = r6.left;
        int r4 = r3 + ((int) ((r7.left - r3) * r5));
        int r8 = r6.top;
        int r9 = r8 + ((int) ((r7.top - r8) * r5));
        int r10 = r6.right;
        int r11 = r10 + ((int) ((r7.right - r10) * r5));
        int r12 = r6.bottom;
        this.rect.set(r4, r9, r11, r12 + ((int) ((r7.bottom - r12) * r5)));
        return this.rect;
    }
}
