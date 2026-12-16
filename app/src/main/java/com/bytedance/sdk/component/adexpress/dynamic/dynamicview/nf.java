package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.GradientDrawable;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class nf extends GradientDrawable {
    private final Paint nf;
    protected Path qam;

    public nf() {
        this.qam = new Path();
        Paint r3 = new Paint(1);
        this.nf = r3;
        r3.setColor(-1);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r9) {
        Path r3 = this.qam;
        if (r3 == null) goto L9;
        if (r3.isEmpty() == true) goto L9;
        int r10 = r9.saveLayer(0.0f, 0.0f, r9.getWidth(), r9.getHeight(), this.nf, 31);
        qam(r9);
        this.nf.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        r9.drawPath(this.qam, this.nf);
        this.nf.setXfermode(null);
        r9.restoreToCount(r10);
        return;
    L9:
        qam(r9);
    }

    protected void qam(Canvas r3) {
        super.draw(r3);
    }

    public void qam(int r7, int r8, int r9, int r10) {
        this.qam.addRect(r7, r8, r9, r10, Path.Direction.CW);
        invalidateSelf();
    }

    public nf(GradientDrawable.Orientation r3, @ColorInt int[] r4) {
        super(r3, r4);
        this.qam = new Path();
        Paint r5 = new Paint(1);
        this.nf = r5;
        r5.setColor(-1);
    }
}
