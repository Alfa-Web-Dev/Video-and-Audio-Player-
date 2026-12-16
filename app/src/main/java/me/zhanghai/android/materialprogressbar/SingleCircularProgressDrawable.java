package me.zhanghai.android.materialprogressbar;

import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes7.dex */
class SingleCircularProgressDrawable extends BaseSingleCircularProgressDrawable implements ShowBackgroundDrawable {
    private static final int LEVEL_MAX = 10000;
    private static final float START_ANGLE_MAX_DYNAMIC = 360.0f;
    private static final float START_ANGLE_MAX_NORMAL = 0.0f;
    private static final float SWEEP_ANGLE_MAX = 360.0f;
    private boolean mShowBackground;
    private final float mStartAngleMax;

    SingleCircularProgressDrawable(int r3) {
        if (r3 != 0) goto L5;
        this.mStartAngleMax = 0.0f;
        return;
    L5:
        if (r3 != 1) goto L9;
        this.mStartAngleMax = 360.0f;
        return;
    L9:
        throw new IllegalArgumentException("Invalid value for style");
    }

    @Override // me.zhanghai.android.materialprogressbar.ShowBackgroundDrawable
    public boolean getShowBackground() {
        return this.mShowBackground;
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseSingleCircularProgressDrawable
    protected void onDrawRing(Canvas r4, Paint r5) {
        int r3 = getLevel();
        if (r3 == 0) goto L10;
        float r6 = r3 / 10000.0f;
        float r7 = this.mStartAngleMax * r6;
        float r8 = r6 * 360.0f;
        drawRing(r4, r5, r7, r8);
        if (this.mShowBackground == false) goto L9;
        drawRing(r4, r5, r7, r8);
        return;
    L9:
        return;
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
