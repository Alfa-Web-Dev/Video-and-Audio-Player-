package com.rocks.music.videoplayer;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
public class SemiCircleDrawable extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f69469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f69470b;

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        Rect r3 = getBounds();
        r5.drawCircle(r3.centerX(), r3.centerY(), this.f69470b, this.f69469a);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        super.onBoundsChange(r3);
        this.f69470b = Math.min(r3.width(), r3.height()) / 2;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.f69469a.setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.f69469a.setColorFilter(r3);
    }
}
