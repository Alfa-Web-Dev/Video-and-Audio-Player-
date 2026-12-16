package com.bytedance.adsdk.ugeno.nf.nf;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes2.dex */
final class qam extends Drawable {
    private Choreographer jdl;
    private final Paint lej;
    private final nf.sh[] nf;
    private final Choreographer.FrameCallback no;
    private final jdl qam;
    private final Path sh;
    private boolean wc;

    qam(jdl r4) {
        this.sh = new Path();
        this.no = new AnonymousClass1(this);
        this.qam = r4;
        this.nf = r4.lej();
        Paint r3 = new Paint(1);
        this.lej = r3;
        r3.setStyle(Paint.Style.FILL);
        if (r4.nf().qam().wc != 1) goto L6;
        r3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.ADD));
        return;
    }

    static /* synthetic */ Choreographer nf(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ boolean qam(qam r3) {
        return r3.wc;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r6) {
        Rect r3 = getBounds();
        if (r3.width() > 0) goto L5;
        return;
    L5:
        if (r3.height() <= 0) goto L20;
        wc r4 = this.qam.qam();
        int r5 = r4.qam;
        if (r5 <= 0) goto L21;
        int r7 = r6.save();
        r6.translate(r3.left, r3.top);
        qam(r6, r4, r5);     // Catch: Throwable -> L14
        r6.restoreToCount(r7);
        return;
    L14:
        th = move-exception;
        r6.restoreToCount(r7);
        throw th;
    L21:
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r3) {
        super.onBoundsChange(r3);
        this.qam.qam(r3.width(), r3.height());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.lej.setColorFilter(r3);
    }

    void nf() {
        this.wc = false;
        Choreographer r3 = this.jdl;
        if (r3 == null) goto L6;
        r3.removeFrameCallback(this.no);
        this.jdl = null;
        return;
    }

    void qam() {
        if (this.wc == false) goto L5;
        return;
    L5:
        this.wc = true;
        Choreographer r3 = Choreographer.getInstance();     // Catch: Throwable -> L8
        this.jdl = r3;     // Catch: Throwable -> L8
        r3.postFrameCallback(this.no);     // Catch: Throwable -> L8
        return;
    L8:
        this.wc = false;
    }

    private void qam(Canvas r19, wc r20, int r21) {
        int r7 = r21;
        int[] r8 = qam(r20, r7);
        float[] r9 = r20.lej;
        float[] r10 = r20.sh;
        float[] r11 = r20.jdl;
        float[] r12 = r20.wc;
        int[] r13 = r20.qgq;
        nf.sh[] r14 = this.nf;
        int r15 = 0;
    L3:
        if (r15 >= r7) goto L27;
        int r3 = r8[r15];
        int r4 = r13[r3];
        if (r4 < 0) goto L26;
        if (r4 >= r14.length) goto L26;
        nf.qam r5 = r14[r4].oe;
        if (r5 == null) goto L26;
        float r6 = r11[r3];
        float r16 = r5.lej * r6;
        float r17 = r5.sh * r6;
        if (r16 <= 0.0f) goto L26;
        if (r17 <= 0.0f) goto L26;
        int r18 = (int) ((r12[r3] * 255.0f) + 0.5f);
        if (r18 <= 0) goto L26;
        if (r18 <= 255) goto L19;
        r18 = 255;
    L19:
        this.lej.setColor(r5.jdl);
        this.lej.setAlpha(r18);
        float r22 = r9[r3];
        float r23 = r10[r3];
        int r24 = r5.nf;
        if (r24 != 1) goto L22;
        float r25 = r16 / 2.0f;
        float r26 = r17 / 2.0f;
        r19.drawRect(r22 - r25, r23 - r26, r25 + r22, r23 + r26, this.lej);
        goto L26
    L22:
        if (r24 == 2) goto L24;
        r19.drawCircle(r22, r23, Math.min(r16, r17) / 2.0f, this.lej);
        goto L26
    L24:
        qam(r19, r22, r23, Math.min(r16, r17) / 2.0f);
    L26:
        r15 = r15 + 1;
        r7 = r21;
        goto L3
    }

    private int[] qam(wc r6, int r7) {
        int[] r3 = r6.xi;
        boolean r4 = false;
        int r5 = 0;
    L3:
        if (r5 >= r7) goto L5;
        r3[r5] = r5;
        r5 = r5 + 1;
        goto L3
    L5:
        int r8 = r6.nf;
        if (r8 != 0) goto L8;
    L15:
        return r3;
    L8:
        if (r8 == 1) goto L15;
        if (r7 <= 1) goto L15;
        if (r8 != 4) goto L14;
        r4 = true;
    L14:
        qam(r3, r6.no, r7, r4);
        goto L15
    }

    private static void qam(int[] r7, float[] r8, int r9, boolean r10) {
        int r3 = 1;
    L3:
        if (r3 >= r9) goto L15;
        int r4 = r7[r3];
        float r5 = r8[r4];
        int r6 = r3 - 1;
        if (r10 == false) goto L10;
    L6:
        if (r6 < 0) goto L14;
        int r11 = r7[r6];
        if (r8[r11] <= r5) goto L14;
        r7[r6 + 1] = r11;
        r6 = r6 - 1;
    L14:
        r7[r6 + 1] = r4;
        r3 = r3 + 1;
    L10:
        if (r6 < 0) goto L14;
        int r12 = r7[r6];
        if (r8[r12] >= r5) goto L14;
        r7[r6 + 1] = r12;
        r6 = r6 - 1;
        goto L10
    }

    private void qam(Canvas r10, float r11, float r12, float r13) {
        float r3 = 0.5f * r13;
        Path r4 = this.sh;
        r4.rewind();
        float r5 = -1.5707964f;
        int r6 = 0;
    L4:
        if (r6 >= 10) goto L14;
        if ((r6 % 2) != 0) goto L8;
        float r7 = r13;
    L9:
        double r8 = r5;
        float r9 = (((float) Math.cos(r8)) * r7) + r11;
        float r14 = (((float) Math.sin(r8)) * r7) + r12;
        if (r6 != 0) goto L12;
        r4.moveTo(r9, r14);
    L13:
        r5 = r5 + 0.62831855f;
        r6 = r6 + 1;
        goto L4
    L12:
        r4.lineTo(r9, r14);
        goto L13
    L8:
        r7 = r3;
        goto L9
    L14:
        r4.close();
        r10.drawPath(r4, this.lej);
    }
}
