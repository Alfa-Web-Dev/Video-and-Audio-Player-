package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes7.dex */
abstract class BaseSingleCircularProgressDrawable extends BaseProgressDrawable {
    private static final RectF RECT_BOUND = null;
    private static final RectF RECT_PADDED_BOUND = null;
    private static final RectF RECT_PROGRESS = null;

    static {
        RECT_BOUND = new RectF(-21.0f, -21.0f, 21.0f, 21.0f);
        RECT_PADDED_BOUND = new RectF(-24.0f, -24.0f, 24.0f, 24.0f);
        RECT_PROGRESS = new RectF(-19.0f, -19.0f, 19.0f, 19.0f);
    }

    BaseSingleCircularProgressDrawable() {
    }

    protected void drawRing(Canvas r7, Paint r8, float r9, float r10) {
        r7.drawArc(RECT_PROGRESS, r9 - 90.0f, r10, false, r8);
    }

    @Override // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onDraw(Canvas r4, int r5, int r6, Paint r7) {
        if (this.mUseIntrinsicPadding == false) goto L5;
        RectF r3 = RECT_PADDED_BOUND;
        r4.scale(r5 / r3.width(), r6 / r3.height());
        r4.translate(r3.width() / 2.0f, r3.height() / 2.0f);
    L6:
        onDrawRing(r4, r7);
        return;
    L5:
        RectF r8 = RECT_BOUND;
        r4.scale(r5 / r8.width(), r6 / r8.height());
        r4.translate(r8.width() / 2.0f, r8.height() / 2.0f);
        goto L6
    }

    protected abstract void onDrawRing(Canvas r3, Paint r4);

    @Override // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onPreparePaint(Paint r3) {
        r3.setStyle(Paint.Style.STROKE);
        r3.setStrokeWidth(4.0f);
    }
}
