package com.rocks.themelibrary.ui;

import android.graphics.Canvas;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: loaded from: classes6.dex */
public class VerticalSeekBar extends AppCompatSeekBar {
    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onDraw(Canvas r3) {
        r3.rotate(-90.0f);
        r3.translate(-getHeight(), 0.0f);
        super.onDraw(r3);
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onMeasure(int r3, int r4) {
        monitor-enter(this);
        super.onMeasure(r4, r3);     // Catch: Throwable -> L6
        setMeasuredDimension(getMeasuredHeight(), getMeasuredWidth());     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r4, r3, r6, r5);
    }

    @Override // android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent r5) {
        if (isEnabled() == true) goto L5;
        return false;
    L5:
        int r3 = r5.getAction();
        if (r3 == 0) goto L11;
        if (r3 == 1) goto L11;
        if (r3 == 2) goto L11;
    L12:
        return true;
    L11:
        setProgress(getMax() - ((int) ((getMax() * r5.getY()) / getHeight())));
        onSizeChanged(getWidth(), getHeight(), 0, 0);
        goto L12
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int r3) {
        monitor-enter(this);
        super.setProgress(r3);     // Catch: Throwable -> L6
        onSizeChanged(getWidth(), getHeight(), 0, 0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
