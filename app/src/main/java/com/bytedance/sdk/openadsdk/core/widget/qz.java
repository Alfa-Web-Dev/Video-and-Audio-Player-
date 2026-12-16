package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes3.dex */
public class qz extends com.bytedance.sdk.openadsdk.core.jdl.sh {
    private final RectF jdl;
    private int lej;
    private int nf;
    private final Paint qam;
    private final Matrix sh;
    private BitmapShader wc;

    public qz(Context r3) {
        this(r3, null);
    }

    private Bitmap qam(Drawable r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof BitmapDrawable) == false) goto L10;
        return ((BitmapDrawable) r6).getBitmap();
    L10:
        if (r6.getIntrinsicWidth() > 0) goto L12;
        int r3 = getWidth();
    L14:
        if (r6.getIntrinsicHeight() > 0) goto L16;
        int r4 = getHeight();
    L17:
        Bitmap r5 = Bitmap.createBitmap(r3, r4, Bitmap.Config.ARGB_8888);
        Canvas r7 = new Canvas(r5);
        r6.setBounds(0, 0, r3, r4);
        r6.draw(r7);
        return r5;
    L16:
        r4 = r6.getIntrinsicHeight();
        goto L17
    L12:
        r3 = r6.getIntrinsicWidth();
        goto L14
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        Drawable r3 = getDrawable();
        if (r3 != null) goto L7;
        super.onDraw(r5);
        return;
    L7:
        if (Build.VERSION.SDK_INT < 28) goto L13;
        if (com.bumptech.glide.load.resource.drawable.a.a(r3) == false) goto L13;
        super.onDraw(r5);
        return;
    L13:
        if (this.wc != null) goto L22;
        Bitmap r4 = qam(r3);
        if (r4 == null) goto L22;
        Shader.TileMode r6 = Shader.TileMode.REPEAT;
        this.wc = new BitmapShader(r4, r6, r6);
        float r7 = 1.0f;
        if (r4.getWidth() == getWidth()) goto L19;
    L20:
        r7 = Math.max((getWidth() * 1.0f) / r4.getWidth(), (getHeight() * 1.0f) / r4.getHeight());
    L21:
        this.sh.setScale(r7, r7);
        this.wc.setLocalMatrix(this.sh);
        goto L22
    L19:
        if (r4.getHeight() == getHeight()) goto L21;
    L22:
        BitmapShader r8 = this.wc;
        if (r8 == null) goto L26;
        this.qam.setShader(r8);
        r5.drawRoundRect(this.jdl, this.nf, this.lej, this.qam);
        return;
    L26:
        super.onDraw(r5);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.jdl.set(0.0f, 0.0f, r3, r4);
    }

    public void setXRound(int r3) {
        this.nf = r3;
        postInvalidate();
    }

    public void setYRound(int r3) {
        this.lej = r3;
        postInvalidate();
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable r3) {
        super.unscheduleDrawable(r3);
        this.wc = null;
    }

    public qz(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public qz(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.nf = 25;
        this.lej = 25;
        this.jdl = new RectF();
        Paint r6 = new Paint();
        this.qam = r6;
        r6.setAntiAlias(true);
        r6.setFilterBitmap(true);
        this.sh = new Matrix();
    }
}
