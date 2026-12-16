package com.yalantis.ucrop.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public class FastBitmapDrawable extends Drawable {
    private int mAlpha;
    private Bitmap mBitmap;
    private int mHeight;
    private final Paint mPaint;
    private int mWidth;

    public FastBitmapDrawable(Bitmap r3) {
        this.mPaint = new Paint(2);
        this.mAlpha = 255;
        setBitmap(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Bitmap r3 = this.mBitmap;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.isRecycled() == true) goto L9;
        r5.drawBitmap(this.mBitmap, null, getBounds(), this.mPaint);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.mAlpha;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.mHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.mWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.mHeight;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.mWidth;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.mAlpha = r3;
        this.mPaint.setAlpha(r3);
    }

    public void setBitmap(Bitmap r3) {
        this.mBitmap = r3;
        if (r3 == null) goto L6;
        this.mWidth = r3.getWidth();
        this.mHeight = this.mBitmap.getHeight();
        return;
    L6:
        this.mHeight = 0;
        this.mWidth = 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.mPaint.setColorFilter(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r3) {
        this.mPaint.setFilterBitmap(r3);
    }
}
