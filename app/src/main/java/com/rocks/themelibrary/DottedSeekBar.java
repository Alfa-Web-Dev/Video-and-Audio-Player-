package com.rocks.themelibrary;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import androidx.appcompat.widget.AppCompatSeekBar;

/* JADX INFO: loaded from: classes6.dex */
public class DottedSeekBar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f74413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Bitmap f74414b;

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    protected synchronized void onDraw(Canvas r9) {
        monitor-enter(this);
        super.onDraw(r9);     // Catch: Throwable -> L13
        float r3 = getMeasuredWidth() / getMax();     // Catch: Throwable -> L13
        int[] r4 = this.f74413a;     // Catch: Throwable -> L13
        if (r4 != null) goto L6;
    L15:
        monitor-exit(this);
        return;
    L6:
        if (r4.length == 0) goto L15;
        if (this.f74414b == null) goto L15;
        int r5 = r4.length;     // Catch: Throwable -> L13
        int r6 = 0;
    L10:
        if (r6 >= r5) goto L15;
        r9.drawBitmap(this.f74414b, r4[r6] * r3, 0.0f, null);     // Catch: Throwable -> L13
        r6 = r6 + 1;
    L13:
        th = move-exception;
        throw th;
    }

    public void setDots(int[] r3) {
        this.f74413a = r3;
        invalidate();
    }

    public void setDotsDrawable(int r3) {
        this.f74414b = BitmapFactory.decodeResource(getResources(), r3);
        invalidate();
    }

    public void setDotsDrawable(Bitmap r3) {
        this.f74414b = r3;
        invalidate();
    }
}
