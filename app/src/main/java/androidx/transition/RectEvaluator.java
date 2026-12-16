package androidx.transition;

import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
class RectEvaluator implements TypeEvaluator<Rect> {
    private Rect mRect;

    RectEvaluator() {
    }

    @Override // android.animation.TypeEvaluator
    public /* bridge */ /* synthetic */ Rect evaluate(float r3, Rect r4, Rect r5) {
        return evaluate2(r3, r4, r5);
    }

    RectEvaluator(Rect r3) {
        this.mRect = r3;
    }

    /* JADX INFO: renamed from: evaluate, reason: avoid collision after fix types in other method */
    public Rect evaluate2(float r5, Rect r6, Rect r7) {
        int r3 = r6.left;
        int r4 = r3 + ((int) ((r7.left - r3) * r5));
        int r8 = r6.top;
        int r9 = r8 + ((int) ((r7.top - r8) * r5));
        int r10 = r6.right;
        int r11 = r10 + ((int) ((r7.right - r10) * r5));
        int r12 = r6.bottom;
        int r13 = r12 + ((int) ((r7.bottom - r12) * r5));
        Rect r14 = this.mRect;
        if (r14 == null) goto L5;
        r14.set(r4, r9, r11, r13);
        return this.mRect;
    L5:
        return new Rect(r4, r9, r11, r13);
    }
}
