package com.squareup.picasso;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
final class PicassoDrawable extends BitmapDrawable {
    private static final Paint DEBUG_PAINT = null;
    private static final float FADE_DURATION = 200.0f;
    int alpha;
    boolean animating;
    private final boolean debugging;
    private final float density;
    private final Picasso.LoadedFrom loadedFrom;
    Drawable placeholder;
    long startTimeMillis;

    static {
        DEBUG_PAINT = new Paint();
    }

    PicassoDrawable(Context r3, Bitmap r4, Drawable r5, Picasso.LoadedFrom r6, boolean r7, boolean r8) {
        super(r3.getResources(), r4);
        this.alpha = 255;
        this.debugging = r8;
        this.density = r3.getResources().getDisplayMetrics().density;
        this.loadedFrom = r6;
        if (r6 == Picasso.LoadedFrom.MEMORY) goto L7;
        if (r7 == true) goto L8;
        this.placeholder = r5;
        this.animating = true;
        this.startTimeMillis = SystemClock.uptimeMillis();
        return;
    L8:
        return;
    }

    private void drawDebugIndicator(Canvas r5) {
        Paint r3 = DEBUG_PAINT;
        r3.setColor(-1);
        r5.drawPath(getTrianglePath(0, 0, (int) (this.density * 16.0f)), r3);
        r3.setColor(this.loadedFrom.debugColor);
        r5.drawPath(getTrianglePath(0, 0, (int) (this.density * 15.0f)), r3);
    }

    private static Path getTrianglePath(int r3, int r4, int r5) {
        Path r6 = new Path();
        float r7 = r3;
        float r8 = r4;
        r6.moveTo(r7, r8);
        r6.lineTo(r3 + r5, r8);
        r6.lineTo(r7, r4 + r5);
        return r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void setBitmap(ImageView r7, Context r8, Bitmap r9, Picasso.LoadedFrom r10, boolean r11, boolean r12) {
        Drawable r3 = r7.getDrawable();
        if ((r3 instanceof Animatable) == false) goto L5;
        ((Animatable) r3).stop();
    L5:
        r7.setImageDrawable(new PicassoDrawable(r8, r9, r3, r10, r11, r12));
    }

    static void setPlaceholder(ImageView r3, Drawable r4) {
        r3.setImageDrawable(r4);
        if ((r3.getDrawable() instanceof Animatable) == false) goto L6;
        ((Animatable) r3.getDrawable()).start();
        return;
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void draw(Canvas r5) {
        if (this.animating == true) goto L5;
        super.draw(r5);
    L13:
        if (this.debugging == false) goto L16;
        drawDebugIndicator(r5);
        return;
    L16:
        return;
    L5:
        float r3 = (SystemClock.uptimeMillis() - this.startTimeMillis) / 200.0f;
        if (r3 < 1.0f) goto L8;
        this.animating = false;
        this.placeholder = null;
        super.draw(r5);
        goto L13
    L8:
        Drawable r4 = this.placeholder;
        if (r4 == null) goto L11;
        r4.draw(r5);
    L11:
        super.setAlpha((int) (this.alpha * r3));
        super.draw(r5);
        super.setAlpha(this.alpha);
        goto L13
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        Drawable r4 = this.placeholder;
        if (r4 == null) goto L5;
        r4.setBounds(r3);
    L5:
        super.onBoundsChange(r3);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.alpha = r3;
        Drawable r4 = this.placeholder;
        if (r4 == null) goto L5;
        r4.setAlpha(r3);
    L5:
        super.setAlpha(r3);
    }

    @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        Drawable r4 = this.placeholder;
        if (r4 == null) goto L5;
        r4.setColorFilter(r3);
    L5:
        super.setColorFilter(r3);
    }
}
