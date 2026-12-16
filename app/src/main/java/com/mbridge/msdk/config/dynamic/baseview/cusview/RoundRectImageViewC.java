package com.mbridge.msdk.config.dynamic.baseview.cusview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.mbridge.msdk.config.dynamic.baseview.ComponentImageView;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public class RoundRectImageViewC extends ComponentImageView {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f52592c;

    public RoundRectImageViewC(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.f52592c = new Paint();
    }

    private Bitmap a(Bitmap r10) {
        if (r10 == null) goto L20;
        if (r10.isRecycled() == true) goto L20;
        int r3 = getWidth();     // Catch: Exception -> L12
        int r4 = getHeight();     // Catch: Exception -> L12
        float r5 = r3 / r10.getWidth();     // Catch: Exception -> L12
        float r6 = r4 / r10.getHeight();     // Catch: Exception -> L12
        Matrix r7 = new Matrix();     // Catch: Exception -> L12
        r7.postScale(r5, r6);     // Catch: Exception -> L12
        Bitmap r8 = r10;
        return Bitmap.createBitmap(r8, 0, 0, r10.getWidth(), r10.getHeight(), r7, true);
    L10:
        e = e;
    L14:
        q0.b("MBRoundRectImageViewC", e.getMessage());
        return r8;
    L12:
        e = e;
        r8 = r10;
    L20:
        return r10;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r6) {
        Drawable r3 = getDrawable();     // Catch: Exception -> L6
        if (r3 != null) goto L8;
        super.onDraw(r6);     // Catch: Exception -> L6
        return;
    L8:
        Bitmap r4 = a(((BitmapDrawable) r3).getBitmap());     // Catch: Exception -> L6
        if (r4 != null) goto L11;
    L22:
        super.onDraw(r6);     // Catch: Exception -> L6
        return;
    L11:
        if (r4.isRecycled() == true) goto L22;
        Bitmap r5 = a(r4, 30);     // Catch: Exception -> L6
        if (r5 != null) goto L16;
    L20:
        super.onDraw(r6);     // Catch: Exception -> L6
        return;
    L16:
        if (r5.isRecycled() == true) goto L20;
        Rect r7 = new Rect(0, 0, r5.getWidth(), r5.getHeight());     // Catch: Exception -> L6
        this.f52592c.reset();     // Catch: Exception -> L6
        r6.drawBitmap(r5, r7, r7, this.f52592c);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        q0.b("MBRoundRectImageViewC", e.getMessage());
    }

    private Bitmap a(Bitmap r8, int r9) {
        if (r8 != null) goto L4;
    L10:
        return r8;
    L4:
        if (r8.isRecycled() == true) goto L10;
        Shader.TileMode r3 = Shader.TileMode.CLAMP;     // Catch: Exception -> L8
        BitmapShader r4 = new BitmapShader(r8, r3, r3);     // Catch: Exception -> L8
        Bitmap r5 = Bitmap.createBitmap(r8.getWidth(), r8.getHeight(), Bitmap.Config.ARGB_4444);     // Catch: Exception -> L8
        Canvas r6 = new Canvas(r5);     // Catch: Exception -> L8
        Paint r7 = new Paint();     // Catch: Exception -> L8
        r7.setAntiAlias(true);     // Catch: Exception -> L8
        r7.setShader(r4);     // Catch: Exception -> L8
        float r10 = r9;
        r6.drawRoundRect(new RectF(0.0f, 0.0f, r8.getWidth(), r8.getHeight()), r10, r10, r7);     // Catch: Exception -> L8
        return r5;
    L8:
        e = move-exception;
        q0.b("MBRoundRectImageViewC", e.getMessage());
        goto L10
    }
}
