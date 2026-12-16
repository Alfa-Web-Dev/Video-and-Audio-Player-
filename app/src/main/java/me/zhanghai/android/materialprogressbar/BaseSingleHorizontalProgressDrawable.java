package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes7.dex */
class BaseSingleHorizontalProgressDrawable extends BaseProgressDrawable {
    private static final int PADDED_INTRINSIC_HEIGHT_DP = 16;
    private static final int PROGRESS_INTRINSIC_HEIGHT_DP = 4;
    protected static final RectF RECT_BOUND = null;
    private static final RectF RECT_PADDED_BOUND = null;
    private int mPaddedIntrinsicHeight;
    private int mProgressIntrinsicHeight;

    static {
        RECT_BOUND = new RectF(-180.0f, -1.0f, 180.0f, 1.0f);
        RECT_PADDED_BOUND = new RectF(-180.0f, -4.0f, 180.0f, 4.0f);
    }

    public BaseSingleHorizontalProgressDrawable(Context r3) {
        float r4 = r3.getResources().getDisplayMetrics().density;
        this.mProgressIntrinsicHeight = Math.round(4.0f * r4);
        this.mPaddedIntrinsicHeight = Math.round(r4 * 16.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.mUseIntrinsicPadding == false) goto L7;
        return this.mPaddedIntrinsicHeight;
    L7:
        return this.mProgressIntrinsicHeight;
    }

    @Override // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onDraw(Canvas r4, int r5, int r6, Paint r7) {
        if (this.mUseIntrinsicPadding == false) goto L5;
        RectF r3 = RECT_PADDED_BOUND;
        r4.scale(r5 / r3.width(), r6 / r3.height());
        r4.translate(r3.width() / 2.0f, r3.height() / 2.0f);
    L6:
        onDrawRect(r4, r7);
        return;
    L5:
        RectF r8 = RECT_BOUND;
        r4.scale(r5 / r8.width(), r6 / r8.height());
        r4.translate(r8.width() / 2.0f, r8.height() / 2.0f);
        goto L6
    }

    protected void onDrawRect(Canvas r3, Paint r4) {
        r3.drawRect(RECT_BOUND, r4);
    }

    @Override // me.zhanghai.android.materialprogressbar.BasePaintDrawable
    protected void onPreparePaint(Paint r3) {
        r3.setStyle(Paint.Style.FILL);
    }
}
