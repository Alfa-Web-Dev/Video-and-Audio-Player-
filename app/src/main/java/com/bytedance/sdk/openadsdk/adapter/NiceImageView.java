package com.bytedance.sdk.openadsdk.adapter;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Xfermode;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.jdl.sh;
import com.bytedance.sdk.openadsdk.utils.yfq;

/* JADX INFO: loaded from: classes3.dex */
public class NiceImageView extends sh {
    private final Path as;
    private final float[] bb;
    private final Xfermode cd;
    private int dvi;
    private final Paint ev;
    private int jdl;
    private final RectF jgs;
    private boolean lej;
    private int mug;
    private boolean nf;
    private int nih;
    private int no;
    private int oe;
    private final Context qam;
    private int qgq;
    private int qi;
    private final float[] qz;
    private int rmk;
    private int sh;
    private Path sks;
    private RectF vpf;
    private int wc;
    private int xi;
    private float xp;

    public NiceImageView(Context r3) {
        this(r3, null);
    }

    private void lej() {
        if (this.nf == true) goto L10;
        int r3 = 0;
        if (this.qgq <= 0) goto L11;
    L7:
        float[] r4 = this.qz;
        if (r3 >= r4.length) goto L14;
        int r5 = this.qgq;
        r4[r3] = r5;
        this.bb[r3] = r5 - (this.sh / 2.0f);
        r3 = r3 + 1;
        goto L7
    L14:
        return;
    L11:
        float[] r6 = this.qz;
        int r7 = this.xi;
        float r8 = r7;
        r6[1] = r8;
        r6[0] = r8;
        int r9 = this.nih;
        float r10 = r9;
        r6[3] = r10;
        r6[2] = r10;
        int r11 = this.oe;
        float r12 = r11;
        r6[5] = r12;
        r6[4] = r12;
        int r13 = this.dvi;
        float r14 = r13;
        r6[7] = r14;
        r6[6] = r14;
        float[] r15 = this.bb;
        int r16 = this.sh;
        float r17 = r7 - (r16 / 2.0f);
        r15[1] = r17;
        r15[0] = r17;
        float r18 = r9 - (r16 / 2.0f);
        r15[3] = r18;
        r15[2] = r18;
        float r19 = r11 - (r16 / 2.0f);
        r15[5] = r19;
        r15[4] = r19;
        float r20 = r13 - (r16 / 2.0f);
        r15[7] = r20;
        r15[6] = r20;
        return;
    }

    private void nf() {
        if (this.nf == false) goto L6;
        float r3 = Math.min(this.qi, this.rmk) / 2.0f;
        this.xp = r3;
        RectF r4 = this.vpf;
        int r5 = this.qi;
        int r6 = this.rmk;
        r4.set((r5 / 2.0f) - r3, (r6 / 2.0f) - r3, (r5 / 2.0f) + r3, (r6 / 2.0f) + r3);
        return;
    L6:
        this.vpf.set(0.0f, 0.0f, this.qi, this.rmk);
        if (this.lej == false) goto L10;
        this.vpf = this.jgs;
        return;
    }

    private void qam(Canvas r11) {
        if (this.nf == false) goto L11;
        int r3 = this.sh;
        if (r3 <= 0) goto L7;
        qam(r11, r3, this.jdl, this.xp - (r3 / 2.0f));
    L7:
        int r4 = this.wc;
        if (r4 <= 0) goto L15;
        qam(r11, r4, this.no, (this.xp - this.sh) - (r4 / 2.0f));
        return;
    L15:
        return;
    L11:
        int r6 = this.sh;
        if (r6 <= 0) goto L16;
        qam(r11, r6, this.jdl, this.jgs, this.qz);
        return;
    }

    private void sh() {
        if (this.nf == true) goto L6;
        this.wc = 0;
        return;
    }

    public void isCircle(boolean r3) {
        this.nf = r3;
        sh();
        nf();
        invalidate();
    }

    public void isCoverSrc(boolean r3) {
        this.lej = r3;
        nf();
        invalidate();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r9) {
        r9.saveLayer(this.vpf, null, 31);
        if (this.lej == true) goto L5;
        int r3 = this.qi;
        int r4 = this.sh;
        int r5 = this.wc;
        int r7 = this.rmk;
        r9.scale((((r3 - (r4 * 2)) - (r5 * 2)) * 1.0f) / r3, (((r7 - (r4 * 2)) - (r5 * 2)) * 1.0f) / r7, r3 / 2.0f, r7 / 2.0f);
    L5:
        super.onDraw(r9);
        this.ev.reset();
        this.as.reset();
        if (this.nf == false) goto L8;
        this.as.addCircle(this.qi / 2.0f, this.rmk / 2.0f, this.xp, Path.Direction.CCW);
    L9:
        this.ev.setAntiAlias(true);
        this.ev.setStyle(Paint.Style.FILL);
        this.ev.setXfermode(this.cd);
        if (Build.VERSION.SDK_INT > 27) goto L12;
        r9.drawPath(this.as, this.ev);
    L13:
        this.ev.setXfermode(null);
        int r6 = this.mug;
        if (r6 == 0) goto L16;
        this.ev.setColor(r6);
        r9.drawPath(this.as, this.ev);
    L16:
        r9.restore();
        qam(r9);
        return;
    L12:
        this.sks.addRect(this.vpf, Path.Direction.CCW);
        this.sks.op(this.as, Path.Op.DIFFERENCE);
        r9.drawPath(this.sks, this.ev);
        goto L13
    L8:
        this.as.addRoundRect(this.vpf, this.bb, Path.Direction.CCW);
        goto L9
    }

    @Override // android.view.View
    protected void onSizeChanged(int r3, int r4, int r5, int r6) {
        super.onSizeChanged(r3, r4, r5, r6);
        this.qi = r3;
        this.rmk = r4;
        qam();
        nf();
    }

    public void setBorderColor(@ColorInt int r3) {
        this.jdl = r3;
        invalidate();
    }

    public void setBorderWidth(int r3) {
        this.sh = yfq.nf(this.qam, r3);
        qam(false);
    }

    public void setCornerBottomLeftRadius(int r3) {
        this.dvi = yfq.nf(this.qam, r3);
        qam(true);
    }

    public void setCornerBottomRightRadius(int r3) {
        this.oe = yfq.nf(this.qam, r3);
        qam(true);
    }

    public void setCornerRadius(int r3) {
        this.qgq = yfq.nf(this.qam, r3);
        qam(false);
    }

    public void setCornerTopLeftRadius(int r3) {
        this.xi = yfq.nf(this.qam, r3);
        qam(true);
    }

    public void setCornerTopRightRadius(int r3) {
        this.nih = yfq.nf(this.qam, r3);
        qam(true);
    }

    public void setInnerBorderColor(@ColorInt int r3) {
        this.no = r3;
        invalidate();
    }

    public void setInnerBorderWidth(int r3) {
        this.wc = yfq.nf(this.qam, r3);
        sh();
        invalidate();
    }

    public void setMaskColor(@ColorInt int r3) {
        this.mug = r3;
        invalidate();
    }

    public NiceImageView(Context r3, @Nullable AttributeSet r4) {
        this(r3, r4, 0);
    }

    public NiceImageView(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.jdl = -1;
        this.no = -1;
        this.qam = r3;
        this.qgq = yfq.nf(r3, 10.0f);
        this.qz = new float[8];
        this.bb = new float[8];
        this.jgs = new RectF();
        this.vpf = new RectF();
        this.ev = new Paint();
        this.as = new Path();
        if (Build.VERSION.SDK_INT > 27) goto L5;
        this.cd = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);
    L6:
        lej();
        sh();
        return;
    L5:
        this.cd = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
        this.sks = new Path();
        goto L6
    }

    private void qam(Canvas r3, int r4, int r5, float r6) {
        qam(r4, r5);
        this.as.addCircle(this.qi / 2.0f, this.rmk / 2.0f, r6, Path.Direction.CCW);
        r3.drawPath(this.as, this.ev);
    }

    private void qam(Canvas r3, int r4, int r5, RectF r6, float[] r7) {
        qam(r4, r5);
        this.as.addRoundRect(r6, r7, Path.Direction.CCW);
        r3.drawPath(this.as, this.ev);
    }

    private void qam(int r3, int r4) {
        this.as.reset();
        this.ev.setStrokeWidth(r3);
        this.ev.setColor(r4);
        this.ev.setStyle(Paint.Style.STROKE);
    }

    private void qam() {
        if (this.nf == true) goto L6;
        RectF r3 = this.jgs;
        int r4 = this.sh;
        r3.set(r4 / 2.0f, r4 / 2.0f, this.qi - (r4 / 2.0f), this.rmk - (r4 / 2.0f));
        return;
    }

    private void qam(boolean r3) {
        if (r3 == false) goto L4;
        this.qgq = 0;
    L4:
        lej();
        qam();
        invalidate();
    }
}
