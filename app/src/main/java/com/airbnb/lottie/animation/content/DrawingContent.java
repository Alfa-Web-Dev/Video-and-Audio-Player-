package com.airbnb.lottie.animation.content;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.utils.DropShadow;

/* JADX INFO: loaded from: classes2.dex */
public interface DrawingContent extends Content {
    void b(RectF r3, Matrix r4, boolean r5);

    void i(Canvas r3, Matrix r4, int r5, DropShadow r6);
}
