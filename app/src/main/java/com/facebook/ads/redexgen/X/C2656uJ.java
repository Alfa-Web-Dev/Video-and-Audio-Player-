package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.widget.ImageView;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2656uJ extends ImageView {
    public float A00;
    public final int A01;
    public final int A02;

    @Nullable
    public final Bitmap A03;

    public C2656uJ(Context r3, int r4, int r5, EnumC2439qn r6) {
        super(r3);
        this.A00 = 1.0f;
        this.A01 = r4;
        this.A02 = r5;
        this.A03 = AbstractC2440qo.A01(r6);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas r7) {
        super.onDraw(r7);
        if (this.A03 == null) goto L6;
        Paint r4 = new Paint(2);
        r4.setColorFilter(new PorterDuffColorFilter(this.A01, PorterDuff.Mode.SRC_IN));
        r7.drawBitmap(this.A03, null, new Rect(0, 0, getWidth(), getHeight()), r4);
        r4.setColorFilter(new PorterDuffColorFilter(this.A02, PorterDuff.Mode.SRC_ATOP));
        Rect fillRect = new Rect(0, 0, (int) (this.A00 * this.A03.getWidth()), this.A03.getHeight());
        Rect drawRect = new Rect(0, 0, (int) (this.A00 * getWidth()), getHeight());
        r7.drawBitmap(this.A03, fillRect, drawRect, r4);
        return;
    }

    public void setFillRatio(float r3) {
        this.A00 = r3;
        postInvalidate();
    }
}
