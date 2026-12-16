package me.zhanghai.android.materialprogressbar;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import androidx.core.view.ViewCompat;
import me.zhanghai.android.materialprogressbar.internal.ThemeUtils;

/* JADX INFO: loaded from: classes7.dex */
abstract class BaseIndeterminateProgressDrawable extends BaseProgressDrawable implements Animatable {
    protected Animator[] mAnimators;

    @SuppressLint({"NewApi"})
    public BaseIndeterminateProgressDrawable(Context r3) {
        setTint(ThemeUtils.getColorFromAttrRes(R.attr.colorControlActivated, ViewCompat.MEASURED_STATE_MASK, r3));
    }

    private boolean isStarted() {
        Animator[] r3 = this.mAnimators;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (r3[r5].isStarted() == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // me.zhanghai.android.materialprogressbar.BaseDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas r3) {
        super.draw(r3);
        if (isStarted() == false) goto L6;
        invalidateSelf();
        return;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        Animator[] r3 = this.mAnimators;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (r3[r5].isRunning() == true) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isStarted() == false) goto L5;
        return;
    L5:
        Animator[] r3 = this.mAnimators;
        int r4 = r3.length;
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L8;
        r3[r5].start();
        r5 = r5 + 1;
        goto L6
    L8:
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        Animator[] r3 = this.mAnimators;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        r3[r5].end();
        r5 = r5 + 1;
        goto L3
    }
}
