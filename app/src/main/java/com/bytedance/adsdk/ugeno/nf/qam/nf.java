package com.bytedance.adsdk.ugeno.nf.qam;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import com.google.android.gms.cast.CastStatusCodes;

/* JADX INFO: loaded from: classes2.dex */
class nf extends Drawable {
    private LinearGradient as;
    private final Path bb;
    private final int[] cd;
    private final float dvi;
    private LinearGradient ev;
    private Bitmap fa;
    private LinearGradient fj;
    private LinearGradient fko;
    private ValueAnimator gow;
    private Paint hvj;
    private boolean il;
    private final int[] jdl;
    private final Paint jgs;
    private LinearGradient kk;
    private final float[] lej;
    private final int mug;
    private final float nf;
    private final boolean nih;
    private final boolean no;
    private final float oe;
    private float ouv;
    private final Drawable qam;
    private final int qgq;
    private final float[] qi;
    private final RectF qz;
    private final RectF rmk;
    private final boolean sh;
    private float sks;
    private LinearGradient ssv;
    private boolean szh;
    private final Matrix vpf;
    private final float[] wc;
    private Paint xb;
    private PorterDuffXfermode xg;
    private final int xi;
    private final Path xp;

    nf(Drawable r3, int[] r4, float[] r5, float r6, float[] r7, boolean r8, int r9, int r10, boolean r11, float r12, float r13, int r14, int[] r15, float[] r16) {
        this.il = true;
        this.qam = r3;
        this.nf = r6;
        this.lej = r7;
        if (r4 == null) goto L6;
        if (r5 == null) goto L6;
        boolean r17 = true;
    L7:
        this.sh = r17;
        this.jdl = r4;
        this.wc = r5;
        this.no = r8;
        if (r9 > 0) goto L11;
        r9 = CastStatusCodes.ERROR_SERVICE_CREATION_FAILED;
    L11:
        this.qgq = r9;
        this.xi = r10;
        this.nih = r11;
        this.dvi = r12;
        this.oe = Math.max(0.0f, Math.min(1.0f, r13));
        this.mug = Math.max(2, Math.min(r14, 50));
        this.cd = r15;
        this.qi = r16;
        this.rmk = new RectF();
        this.xp = new Path();
        this.qz = new RectF();
        this.bb = new Path();
        this.vpf = new Matrix();
        Paint r18 = new Paint(1);
        this.jgs = r18;
        r18.setStyle(Paint.Style.STROKE);
        r18.setStrokeWidth(r6);
        if (r11 == false) goto L15;
        Paint r19 = new Paint(1);
        this.xb = r19;
        Paint.Style r20 = Paint.Style.FILL;
        r19.setStyle(r20);
        Paint r21 = new Paint(1);
        this.hvj = r21;
        r21.setStyle(r20);
        this.xg = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
        return;
    L15:
        return;
    L6:
        r17 = false;
        goto L7
    }

    private void jdl() {
        nf();
        this.szh = false;
        ValueAnimator r3 = ValueAnimator.ofFloat(new float[]{0.0f, this.sks});
        this.gow = r3;
        r3.setDuration(this.qgq);
        this.gow.setInterpolator(new LinearInterpolator());
        int r4 = this.xi;
        if (r4 != (-1)) goto L5;
        this.gow.setRepeatCount(-1);
    L6:
        this.gow.setRepeatMode(1);
        this.gow.addUpdateListener(new AnonymousClass1(this));
        this.gow.start();
        return;
    L5:
        this.gow.setRepeatCount(Math.max(0, r4 - 1));
        goto L6
    }

    static /* synthetic */ LinearGradient lej(nf r3) {
        return r3.as;
    }

    static /* synthetic */ LinearGradient nf(nf r3) {
        return r3.ev;
    }

    static /* synthetic */ Matrix qam(nf r3) {
        return r3.vpf;
    }

    private void sh() {
        RectF r3 = this.qz;
        float r4 = r3.left;
        float r6 = r3.top;
        float r12 = r3.right;
        float r15 = r3.bottom;
        this.ouv = Math.min(this.dvi, Math.min(r3.width(), this.qz.height()) / 2.0f);
        int r5 = this.mug;
        int[] r7 = new int[r5];
        float[] r8 = new float[r5];
        int r9 = 0;
    L3:
        int r10 = this.mug;
        if (r9 >= r10) goto L10;
        float r11 = r9 / (r10 - 1);
        r8[r9] = r11;
        if (r9 != (r10 - 1)) goto L8;
        r7[r9] = 16777215;
    L9:
        r9 = r9 + 1;
        goto L3
    L8:
        double r13 = r11;
        r7[r9] = (((int) (Math.exp(((-4.0d) * r13) * r13) * 255.0d)) << 24) | ViewCompat.MEASURED_SIZE_MASK;
        goto L9
    L10:
        float r14 = this.ouv + r6;
        Shader.TileMode r20 = Shader.TileMode.CLAMP;
        this.ssv = new LinearGradient(0.0f, r6, 0.0f, r14, r7, r8, r20);
        this.fko = new LinearGradient(0.0f, r15, 0.0f, r15 - this.ouv, r7, r8, r20);
        this.kk = new LinearGradient(r4, 0.0f, r4 + this.ouv, 0.0f, r7, r8, r20);
        this.fj = new LinearGradient(r12, 0.0f, r12 - this.ouv, 0.0f, r7, r8, r20);
        this.xb.setShader(this.as);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas r3) {
        this.qam.draw(r3);
        if (this.nih == false) goto L8;
        if (this.as == null) goto L8;
        qam(r3);
    L8:
        if (this.sh == true) goto L10;
        return;
    L10:
        if (this.ev == null) goto L14;
        r3.drawPath(this.xp, this.jgs);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r9) {
        super.onBoundsChange(r9);
        this.qam.setBounds(r9);
        float r3 = this.nf / 2.0f;
        this.rmk.set(r9.left + r3, r9.top + r3, r9.right - r3, r9.bottom - r3);
        this.xp.reset();
        float[] r4 = this.lej;
        if (r4 == null) goto L5;
        this.xp.addRoundRect(this.rmk, r4, Path.Direction.CW);
    L6:
        this.qz.set(r9.left, r9.top, r9.right, r9.bottom);
        this.bb.reset();
        float[] r10 = this.lej;
        if (r10 == null) goto L9;
        this.bb.addRoundRect(this.qz, r10, Path.Direction.CW);
    L10:
        this.sks = this.rmk.width();
        if (this.sh == false) goto L14;
        this.ev = new LinearGradient(0.0f, 0.0f, this.sks, 0.0f, this.jdl, this.wc, Shader.TileMode.REPEAT);
        this.vpf.reset();
        this.jgs.setShader(this.ev);
    L14:
        if (this.nih == false) goto L17;
        this.as = new LinearGradient(0.0f, 0.0f, this.sks, 0.0f, this.cd, this.qi, Shader.TileMode.REPEAT);
        sh();
        this.il = true;
    L17:
        if (this.szh == false) goto L20;
        jdl();
        return;
    L20:
        return;
    L9:
        this.bb.addRect(this.qz, Path.Direction.CW);
        goto L10
    L5:
        this.xp.addRect(this.rmk, Path.Direction.CW);
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r3) {
        this.qam.setAlpha(r3);
        this.jgs.setAlpha(r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r3) {
        this.qam.setColorFilter(r3);
    }

    private void qam(Canvas r11) {
        RectF r3 = this.qz;
        float r4 = r3.left;
        float r5 = r3.top;
        float r6 = r3.right;
        float r7 = r3.bottom;
        float r8 = this.ouv;
        int r9 = (int) (r6 - r4);
        int r10 = (int) (r7 - r5);
        if (r9 <= 0) goto L26;
        if (r10 <= 0) goto L26;
        if (this.no == false) goto L9;
        r11.save();
        r11.clipPath(this.bb);
        r11.saveLayer(r4, r5, r6, r7, null);
        qam(r11, r4, r5, r6, r7, r8);
        this.xb.setAlpha((int) (this.oe * 255.0f));
        this.xb.setXfermode(this.xg);
        r11.drawRect(r4, r5, r6, r7, this.xb);
        this.xb.setXfermode(null);
        r11.restore();
        r11.restore();
        return;
    L9:
        if (this.il == true) goto L18;
        Bitmap r12 = this.fa;
        if (r12 == null) goto L18;
        if (r12.getWidth() < r9) goto L18;
        if (this.fa.getHeight() < r10) goto L18;
        nf r13 = this;
    L22:
        r11.drawBitmap(r13.fa, r4, r5, null);
        return;
    L18:
        Bitmap r14 = this.fa;
        if (r14 == null) goto L21;
        r14.recycle();
    L21:
        this.fa = Bitmap.createBitmap(r9, r10, Bitmap.Config.ARGB_8888);
        Canvas r15 = new Canvas(this.fa);
        r15.translate(-r4, -r5);
        r15.save();
        r15.clipPath(this.bb);
        r15.saveLayer(r4, r5, r6, r7, null);
        qam(r15, r4, r5, r6, r7, r8);
        r13 = this;
        r4 = r4;
        r5 = r5;
        r13.xb.setAlpha((int) (r13.oe * 255.0f));
        r13.xb.setXfermode(r13.xg);
        r15.drawRect(r4, r5, r6, r7, r13.xb);
        r13.xb.setXfermode(null);
        r15.restore();
        r15.restore();
        r13.il = false;
    }

    boolean lej() {
        return this.no;
    }

    void nf() {
        this.szh = false;
        ValueAnimator r3 = this.gow;
        if (r3 == null) goto L6;
        r3.cancel();
        this.gow = null;
        return;
    }

    private void qam(Canvas r9, float r10, float r11, float r12, float r13, float r14) {
        this.hvj.setShader(this.ssv);
        r9.drawRect(r10, r11, r12, r11 + r14, this.hvj);
        this.hvj.setShader(this.fko);
        r9.drawRect(r10, r13 - r14, r12, r13, this.hvj);
        this.hvj.setShader(this.kk);
        r9.drawRect(r10, r11, r10 + r14, r13, this.hvj);
        this.hvj.setShader(this.fj);
        r9.drawRect(r12 - r14, r11, r12, r13, this.hvj);
    }

    void qam() {
        if (this.no == false) goto L15;
        this.szh = true;
        if (this.sks > 0.0f) goto L8;
        return;
    L8:
        if (this.ev == null) goto L10;
    L11:
        jdl();
        return;
    L10:
        if (this.as != null) goto L11;
        return;
    }
}
