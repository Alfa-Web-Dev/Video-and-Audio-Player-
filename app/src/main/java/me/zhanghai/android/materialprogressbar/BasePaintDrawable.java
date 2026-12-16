package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes7.dex */
abstract class BasePaintDrawable extends BaseDrawable {
    private Paint mPaint;

    BasePaintDrawable() {
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable
    protected final void onDraw(Canvas r3, int r4, int r5) {
        if (this.mPaint != null) goto L5;
        Paint r6 = new Paint();
        this.mPaint = r6;
        r6.setAntiAlias(true);
        this.mPaint.setColor(ViewCompat.MEASURED_STATE_MASK);
        onPreparePaint(this.mPaint);
    L5:
        this.mPaint.setAlpha(this.mAlpha);
        this.mPaint.setColorFilter(getColorFilterForDrawing());
        onDraw(r3, r4, r5, this.mPaint);
    }

    protected abstract void onDraw(Canvas r3, int r4, int r5, Paint r6);

    protected abstract void onPreparePaint(Paint r3);
}
