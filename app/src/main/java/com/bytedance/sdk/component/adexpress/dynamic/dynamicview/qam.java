package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* JADX INFO: loaded from: classes2.dex */
public class qam extends nf {
    private final Bitmap lej;
    private final Rect nf;
    private final Paint sh;

    public qam(Bitmap r3, nf r4) {
        this.nf = new Rect();
        this.sh = new Paint(1);
        this.lej = r3;
        if (r4 == null) goto L6;
        this.qam = r4.qam;
        return;
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r10) {
        super.onBoundsChange(r10);
        int r3 = r10.height();
        int r11 = r10.width();
        int r4 = this.lej.getWidth();
        int r5 = this.lej.getHeight();
        this.nf.set(0, 0, r4, r5);
        if (r5 < r3) goto L11;
        if (r4 < r11) goto L11;
        if (r4 <= r11) goto L8;
        Rect r6 = this.nf;
        int r7 = (r4 - r11) / 2;
        r6.left = r7;
        r6.right = r7 + r11;
    L8:
        if (r5 <= r3) goto L17;
        Rect r12 = this.nf;
        int r8 = (r5 - r3) / 2;
        r12.top = r8;
        r12.bottom = r8 + r3;
        return;
    L17:
        return;
    L11:
        float r9 = r3;
        float r13 = r9 * 1.0f;
        float r14 = r5;
        float r15 = r13 / r14;
        float r16 = r11;
        float r17 = 1.0f * r16;
        float r18 = r4;
        if (Math.max(r15, r17 / r18) <= r15) goto L15;
        int r19 = (int) ((r13 / r16) * r18);
        Rect r20 = this.nf;
        int r21 = (r5 - r19) / 2;
        r20.top = r21;
        r20.bottom = r21 + r19;
        return;
    L15:
        int r110 = (int) ((r17 / r9) * r14);
        Rect r22 = this.nf;
        int r23 = (r4 - r110) / 2;
        r22.left = r23;
        r22.right = r23 + r110;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nf
    protected void qam(Canvas r5) {
        r5.drawBitmap(this.lej, this.nf, getBounds(), this.sh);
    }
}
