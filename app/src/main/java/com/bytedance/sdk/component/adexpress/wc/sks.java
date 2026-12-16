package com.bytedance.sdk.component.adexpress.wc;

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
import android.widget.ImageView;
import com.bumptech.glide.load.resource.drawable.a;

/* JADX INFO: loaded from: classes2.dex */
public class sks extends ImageView {
    private int lej;
    private int nf;
    private Paint qam;
    private Matrix sh;

    public sks(Context r3) {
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
    protected void onDraw(Canvas r6) {
        Drawable r3 = getDrawable();
        if (Build.VERSION.SDK_INT >= 28) goto L5;
    L8:
        if (r3 == null) goto L20;
        Bitmap r4 = qam(r3);
        if (r4 == null) goto L18;
        Shader.TileMode r5 = Shader.TileMode.REPEAT;
        BitmapShader r7 = new BitmapShader(r4, r5, r5);
        float r8 = 1.0f;
        if (r4.getWidth() == getWidth()) goto L14;
    L15:
        r8 = Math.max((getWidth() * 1.0f) / r4.getWidth(), (getHeight() * 1.0f) / r4.getHeight());
    L16:
        this.sh.setScale(r8, r8);
        r7.setLocalMatrix(this.sh);
        this.qam.setShader(r7);
        r6.drawRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), this.nf, this.lej, this.qam);
        return;
    L14:
        if (r4.getHeight() == getHeight()) goto L16;
    L18:
        super.onDraw(r6);
        return;
    L20:
        super.onDraw(r6);
        return;
    L5:
        if (a.a(r3) == false) goto L8;
        super.onDraw(r6);
    }

    public void setXRound(int r3) {
        this.nf = r3;
        postInvalidate();
    }

    public void setYRound(int r3) {
        this.lej = r3;
        postInvalidate();
    }

    public sks(Context r3, AttributeSet r4) {
        this(r3, r4, 0);
    }

    public sks(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.nf = 25;
        this.lej = 25;
        Paint r6 = new Paint();
        this.qam = r6;
        r6.setAntiAlias(true);
        this.qam.setFilterBitmap(true);
        this.sh = new Matrix();
    }
}
