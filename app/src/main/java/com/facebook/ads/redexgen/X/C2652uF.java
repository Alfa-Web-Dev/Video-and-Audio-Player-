package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2652uF extends ImageView {
    public final float A00;
    public final int A01;
    public final int A02;
    public final Bitmap A03;

    public C2652uF(C0952Hc r3, int r4, int r5, EnumC2439qn r6) {
        super(r3);
        this.A00 = 1.0f;
        this.A01 = r4;
        this.A02 = r5;
        this.A03 = AbstractC2440qo.A01(r6);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas r7) {
        super.onDraw(r7);
        Paint r4 = new Paint(2);
        r4.setColorFilter(new PorterDuffColorFilter(this.A01, PorterDuff.Mode.SRC_IN));
        r7.drawBitmap(this.A03, null, new Rect(0, 0, getWidth(), getHeight()), r4);
        r4.setColorFilter(new PorterDuffColorFilter(this.A02, PorterDuff.Mode.SRC_ATOP));
        Rect fillRect = new Rect(0, 0, (int) (this.A03.getWidth() * 1.0f), this.A03.getHeight());
        Rect drawRect = new Rect(0, 0, (int) (getWidth() * 1.0f), getHeight());
        r7.drawBitmap(this.A03, fillRect, drawRect, r4);
    }
}
