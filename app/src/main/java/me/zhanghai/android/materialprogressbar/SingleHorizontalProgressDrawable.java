package me.zhanghai.android.materialprogressbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes7.dex */
class SingleHorizontalProgressDrawable extends BaseSingleHorizontalProgressDrawable implements ShowBackgroundDrawable {
    private static final int LEVEL_MAX = 10000;
    private boolean mShowBackground;

    public SingleHorizontalProgressDrawable(Context r3) {
        super(r3);
    }

    @Override // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
        return this.mShowBackground;
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseSingleHorizontalProgressDrawable
    protected void onDrawRect(Canvas r6, Paint r7) {
        int r3 = getLevel();
        if (r3 != 0) goto L5;
        return;
    L5:
        int r4 = r6.save();
        r6.scale(r3 / 10000.0f, 1.0f, BaseSingleHorizontalProgressDrawable.RECT_BOUND.left, 0.0f);
        super.onDrawRect(r6, r7);
        if (this.mShowBackground == false) goto L8;
        super.onDrawRect(r6, r7);
    L8:
        r6.restoreToCount(r4);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r3) {
        invalidateSelf();
        return true;
    }

    @Override // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public void setShowBackground(boolean r3) {
        if (this.mShowBackground == r3) goto L6;
        this.mShowBackground = r3;
        invalidateSelf();
        return;
    }
}
