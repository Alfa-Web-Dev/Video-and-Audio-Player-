package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class bb extends Drawable {
    private int lej;
    private int nf;
    private Paint qam;
    private RectF sh;

    public bb(int r3, int r4) {
        this.lej = r3;
        this.nf = r4;
        Paint r5 = new Paint();
        this.qam = r5;
        r5.setColor(0);
        this.qam.setAntiAlias(true);
        this.qam.setShadowLayer(r4, 0.0f, 0.0f, ViewCompat.MEASURED_STATE_MASK);
        this.qam.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r5) {
        RectF r3 = this.sh;
        int r4 = this.lej;
        r5.drawRoundRect(r3, r4, r4, this.qam);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.qam.setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int r3, int r4, int r5, int r6) {
        super.setBounds(r3, r4, r5, r6);
        int r7 = this.nf;
        this.sh = new RectF(r3 + r7, r4 + r7, r5 - r7, r6 - r7);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.qam.setColorFilter(r3);
    }
}
